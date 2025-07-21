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
public class LocationServiceImp implements LocationService {
    private final GpsLocationRepository locationRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public LocationServiceImp(GpsLocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public List<GpsData> getByUserId(int userId) {
        return locationRepository.findByCareReceiver_Id(userId);
    }


    public GpsData addGpsData(double latitude, double longitude, LocalDateTime timeStamp) {
        GpsData newGps = new GpsData();
        newGps.setLatitude(latitude);
        newGps.setLongitude(longitude);
        newGps.setTime(timeStamp);
        locationRepository.save(newGps);
        return newGps;
    }




    public GpsData getLatestLocation(int receiverId){
        return locationRepository.findFirstByCareReceiver_IdOrderByIdDesc(receiverId);
//        GpsData latestGps = locationRepository.findFirstByOrderByIdDesc(receiverId);
//        return latestGps;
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




    public List<GpsData> getLocationsForUserAndDate(int userId,LocalDate date) {
        List<GpsData> allLocations = locationRepository.findByCareReceiver_Id(userId);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return allLocations.stream()
                .filter(gps -> gps.getTime().toLocalDate().equals(date)) // Compare only the date part
                .collect(Collectors.toList());
    }


    public double getTotalDistanceTraveledForUserAndDate(int userId, LocalDate date) {
        List<GpsData> locations = getLocationsForUserAndDate(userId, date);
        if (locations.size() < 2) return 0.0;

        double totalDistance = 0.0;
        for (int i = 0; i < locations.size() - 1; i++) {
            totalDistance += calculateDistance(locations.get(i), locations.get(i + 1));
        }

        return roundToTwoDecimalPlaces(totalDistance);
    }


    public String getWalkDurationForUserAndDate(int userId, LocalDate date) {
        List<GpsData> locations = getLocationsForUserAndDate(userId, date);
        if (locations.isEmpty()) return "No data available";

        LocalDateTime startTime = locations.get(0).getTime();
        LocalDateTime endTime = locations.get(locations.size() - 1).getTime();
        Duration duration = Duration.between(startTime, endTime);

        return String.format("%02d:%02d:%02d", duration.toHours(), duration.toMinutes() % 60, duration.getSeconds() % 60);
    }


    public String getStartStreetForUserAndDate(int userId, LocalDate date) {
        List<GpsData> locations = getLocationsForUserAndDate(userId, date);
        if (locations.isEmpty()) return "No data available";

        return getStreetName(locations.get(0).getLatitude(), locations.get(0).getLongitude());
    }



    public String getEndStreetForUserAndDate(int userId, LocalDate date) {
        List<GpsData> locations = getLocationsForUserAndDate(userId, date);
        if (locations.isEmpty()) return "No data available";

        return getStreetName(locations.get(locations.size() - 1).getLatitude(), locations.get(locations.size() - 1).getLongitude());
    }













}
