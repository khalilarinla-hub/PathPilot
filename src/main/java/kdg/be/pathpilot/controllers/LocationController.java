package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.dto.GpsRequestData;
import kdg.be.pathpilot.service.LocationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    private final LocationService locationService;
    private static final Logger logger = LoggerFactory.getLogger(LocationController.class);


    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping
    public ResponseEntity<String> addGpsData(@RequestBody GpsRequestData gpsData) {
        if (gpsData != null) {
            logger.info("Received GPS data: {}", gpsData);
            locationService.addGpsData(gpsData.getLatitude(), gpsData.getLongitude(), gpsData.getTime(), gpsData.getSerialNumber(), gpsData.isStart());
            return ResponseEntity.ok("Location received");
        } else {
            logger.warn("No location data provided in request");
            return ResponseEntity.badRequest().body("Invalid location data");
        }
    }

    @GetMapping("/latest")
    public ResponseEntity<GpsData> getLatestLocation(@RequestParam int receiverId) {
        GpsData latestLocation = locationService.getLatestLocation(receiverId);
        if (latestLocation != null) {
            logger.info("Returning latest GPS data: {}", latestLocation);
            return ResponseEntity.ok(latestLocation);
        } else {
            logger.warn("No latest GPS data available");
            return ResponseEntity.ok(new GpsData());
        }
    }
}
