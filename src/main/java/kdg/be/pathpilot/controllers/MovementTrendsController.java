package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.dto.FrequentRoutesDto;
import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.service.LocationService;
import kdg.be.pathpilot.service.RouteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MovementTrendsController {

    private final LocationService locationService;
    private final RouteService routeService;
    private static final Logger logger = LoggerFactory.getLogger(MovementTrendsController.class);


    public MovementTrendsController(LocationService locationService, RouteService routeService) {
        this.locationService = locationService;
        this.routeService = routeService;
    }

    @PostMapping("/gps")
    public ResponseEntity<String> getGps(@RequestBody GpsData gpsData) {
        if (gpsData != null) {
            try {
                logger.info("Received GPS data: {}", gpsData);
                locationService.addGpsData(gpsData.getLatitude(), gpsData.getLongitude(), gpsData.getTime());
                return ResponseEntity.ok("Location received");
            } catch (Exception e) {
                logger.error("Error processing GPS data: {}", e.getMessage());
                return ResponseEntity.status(500).body("An error occurred while processing GPS data");
            }
        } else {
            logger.warn("Invalid GPS data received in request");
            return ResponseEntity.badRequest().body("Invalid GPS data");
        }
    }

    @GetMapping("/movement-trends/{date}")
    public ResponseEntity<List<GpsData>> getLocationsByDate(@PathVariable String date) {
        try {
            logger.info("Fetching locations for date: {}", date);
            List<GpsData> locations = locationService.getLocationsByDate(date);
            return ResponseEntity.ok(locations);
        } catch (Exception e) {
            logger.error("Error fetching locations for date {}: {}", date, e.getMessage());
            return ResponseEntity.status(500).body(null);
        }
    }

    @GetMapping("/api/routes")
    public ResponseEntity<List<FrequentRoutesDto>> getFrequentRoutes() {
        try {
            logger.info("Fetching frequent routes");
            List<GpsData> gpsData = locationService.getAllLocations();
            List<FrequentRoutesDto> routes = routeService.detectFrequentRoutes(gpsData);
            return ResponseEntity.ok(routes);
        } catch (Exception e) {
            logger.error("Error fetching frequent routes: {}", e.getMessage());
            return ResponseEntity.status(500).body(null);
        }
    }
}
