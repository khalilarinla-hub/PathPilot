package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.domain.Obstacle;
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


    public GpsData addGpsData(double latitude, double longitude, String time) {
        GpsData newGps = new GpsData();
        newGps.setLatitude(latitude);
        newGps.setLongitude(longitude);
        newGps.setTime(time);
        locationRepository.save(newGps);
        return newGps;
    }


    public GpsData getLatestLocation(){
        GpsData latestGps = locationRepository.findFirstByOrderByIdDesc();
        return latestGps;
    }

    public List<GpsData> getAllLocations() {
        return locationRepository.findAll();
    }


    public GpsData getFirstLocation() {
        return locationRepository.findFirstByOrderByIdAsc(); // Fetch the record with the smallest ID
    }


    public GpsData getLastLocation() {
        return locationRepository.findFirstByOrderByIdDesc();
    }


    public double getTotalDistanceTraveledToday() {
        List<GpsData> todayLocations = getLocationsForToday();
        if (todayLocations.size() < 2) {
            return 0.0; // Not enough data points to calculate distance
        }

        double totalDistance = 0.0;
        for (int i = 0; i < todayLocations.size() - 1; i++) {
            GpsData point1 = todayLocations.get(i);
            GpsData point2 = todayLocations.get(i + 1);
            totalDistance += calculateDistance(point1, point2);
        }
        return roundToTwoDecimalPlaces(totalDistance);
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




    public String getStartStreet() {
        List<GpsData> todayLocations = getLocationsForToday();
        if (todayLocations.isEmpty()) {
            return "No data available for today"; // Handle the case where there's no data for today
        }

        GpsData startLocation = todayLocations.get(0); // Get the first location of the day
        return getStreetName(startLocation.getLatitude(), startLocation.getLongitude());
    }



    public String getEndStreet() {
        List<GpsData> todayLocations = getLocationsForToday();
        if (todayLocations.isEmpty()) {
            return "No data available for today"; // Handle the case where there's no data for today
        }

        GpsData endLocation = todayLocations.get(todayLocations.size() - 1); // Get the last location of the day
        return getStreetName(endLocation.getLatitude(), endLocation.getLongitude());
    }


    public List<GpsData> getLocationsForToday() {
        List<GpsData> allLocations = getAllLocations(); // Ensure this fetches all GPS data
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return allLocations.stream()
                .filter(gps -> gps.getTime().startsWith(today.format(formatter)))
                .collect(Collectors.toList());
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


    public String getWalkDurationForToday() {
        List<GpsData> todayLocations = getLocationsForToday();

        if (todayLocations.isEmpty()) {
            return "No data available"; // No GPS data for today
        }

        // Get the earliest and latest times from today's locations
        String startTime = todayLocations.get(0).getTime();
        String endTime = todayLocations.get(todayLocations.size() - 1).getTime();

        // Parse times as LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime start = LocalDateTime.parse(startTime, formatter);
        LocalDateTime end = LocalDateTime.parse(endTime, formatter);

        // Calculate duration
        Duration duration = Duration.between(start, end);

        // Format the duration as HH:mm:ss
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;

        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }







}
