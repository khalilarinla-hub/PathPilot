package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class LocationService {
    private final GpsLocationRepository locationRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public LocationService(GpsLocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }


    public GpsData addGpsData(double latitude, double longitude, LocalDateTime timeStamp) {
        GpsData newGps = new GpsData();
        newGps.setLatitude(latitude);
        newGps.setLongitude(longitude);
        newGps.setTime(timeStamp);
        locationRepository.save(newGps);        return newGps;
    }


    public GpsData getLatestLocation(){
        GpsData latestGps = locationRepository.findFirstByOrderByIdDesc();
        return latestGps;
    }

    public List<GpsData> getAllLocations() {
        return locationRepository.findAll();
    }

    public List<GpsData> getLocationsByDate(String date) {
        LocalDate startOfDay = LocalDate.parse(date);
        LocalDateTime start = startOfDay.atStartOfDay();
        LocalDateTime end = startOfDay.atTime(23, 59, 59);

    return locationRepository.findByTimeBetween(start, end);}

    public GpsData getFirstLocation() {
        return locationRepository.findFirstByOrderByIdAsc(); // Fetch the record with the smallest ID
    }


    public GpsData getLastLocation() {
        return locationRepository.findFirstByOrderByIdDesc();
    }




    public String getStreetName(double latitude, double longitude) {
        String url = "https://nominatim.openstreetmap.org/reverse?format=json&lat=" + latitude + "&lon=" + longitude + "&addressdetails=1";
        try {
            // Call API and get address
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);

            // Check if response contains the address key
            if (response != null && response.containsKey("address")) {
                Map<String, Object> address = (Map<String, Object>) response.get("address");

                // Safely extract street and postcode
                String street = (address.get("road") != null) ? address.get("road").toString() : "Unknown Street";
                String postcode = (address.get("postcode") != null) ? address.get("postcode").toString() : "Unknown Postcode";

                // Return combined result
                return street + " (" + postcode + ")";
            }

            return "Address Not Found";
        } catch (Exception e) {
            return "Address Not Found";
        }
    }



    private double calculateDistance(GpsData point1, GpsData point2) {
        final int EARTH_RADIUS = 6371; // Radius of Earth in kilometers

        double lat1 = point1.getLatitude();
        double lon1 = point1.getLongitude();
        double lat2 = point2.getLatitude();
        double lon2 = point2.getLongitude();

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS * c; // Distance in kilometers
    }



    private double roundToTwoDecimalPlaces(double value) {
        BigDecimal bd = BigDecimal.valueOf(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }




    public List<GpsData> getLocationsForDate(LocalDate date) {
        List<GpsData> allLocations = getAllLocations();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return allLocations.stream()
                .filter(gps -> gps.getTime().toLocalDate().equals(date))
                .collect(Collectors.toList());
//                .filter(gps -> gps.getTime().startsWith(date.format(formatter)))
//                .collect(Collectors.toList());
    }

    public double getTotalDistanceTraveledForDate(LocalDate date) {
        List<GpsData> locations = getLocationsForDate(date);
        if (locations.size() < 2) {
            return 0.0; // Not enough data points
        }

        double totalDistance = 0.0;
        for (int i = 0; i < locations.size() - 1; i++) {
            GpsData point1 = locations.get(i);
            GpsData point2 = locations.get(i + 1);
            totalDistance += calculateDistance(point1, point2);
        }
        return roundToTwoDecimalPlaces(totalDistance);
    }

    public String getWalkDurationForDate(LocalDate date) {
        List<GpsData> locations = getLocationsForDate(date);

        if (locations.isEmpty()) {
            return "No data available";
        }

        String startTime = String.valueOf(locations.get(0).getTime());
        String endTime = String.valueOf(locations.get(locations.size() - 1).getTime());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime start = LocalDateTime.parse(startTime, formatter);
        LocalDateTime end = LocalDateTime.parse(endTime, formatter);

        Duration duration = Duration.between(start, end);
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;

        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    public String getStartStreetForDate(LocalDate date) {
        List<GpsData> locations = getLocationsForDate(date);
        if (locations.isEmpty()) {
            return "No data available";
        }

        GpsData startLocation = locations.get(0);
        return getStreetName(startLocation.getLatitude(), startLocation.getLongitude());
    }

    public String getEndStreetForDate(LocalDate date) {
        List<GpsData> locations = getLocationsForDate(date);
        if (locations.isEmpty()) {
            return "No data available";
        }

        GpsData endLocation = locations.get(locations.size() - 1);
        return getStreetName(endLocation.getLatitude(), endLocation.getLongitude());
    }








}
