package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.dto.GpsRequestData;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import kdg.be.pathpilot.service.LocationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    private final LocationService locationService;
    private final GpsLocationRepository gpsLocationRepository;
    private static final Logger logger = LoggerFactory.getLogger(LocationController.class);

    public LocationController(LocationService locationService, GpsLocationRepository gpsLocationRepository) {
        this.locationService = locationService;
        this.gpsLocationRepository = gpsLocationRepository;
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
    public ResponseEntity<?> getLatestLocation(@RequestParam int receiverId) {
        try {
            GpsData latestGpsData = gpsLocationRepository.findLatestGpsByCareReceiverId(receiverId);
            if (latestGpsData == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No GPS data found for receiverId: " + receiverId);
            }

            String careReceiverName = latestGpsData.getSmartStick().getCareReceiver().getName();

            Map<String, Object> response = Map.of(
                    "latitude", latestGpsData.getLatitude(),
                    "longitude", latestGpsData.getLongitude(),
                    "time", latestGpsData.getTime(),
                    "careReceiverName", careReceiverName
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching location data");
        }
    }
}