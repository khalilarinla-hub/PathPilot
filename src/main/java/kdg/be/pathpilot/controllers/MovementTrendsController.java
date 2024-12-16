package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.FrequentRoutes;
import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.service.LocationService;
import kdg.be.pathpilot.service.RouteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MovementTrendsController {

    private final LocationService locationService;
    private final RouteService routeService;

    public MovementTrendsController(LocationService locationService, RouteService routeService) {
        this.locationService = locationService;
        this.routeService = routeService;
    }

    @PostMapping("/gps")
    public ResponseEntity<String> getGps(@RequestBody GpsData gpsData) {
        if (gpsData != null) {
            locationService.addGpsData(gpsData.getLatitude(), gpsData.getLongitude(), gpsData.getTime());
            return ResponseEntity.ok("Location received");
        } else {
            return ResponseEntity.badRequest().body("Invalid GPS data");
        }
    }

    @GetMapping("/movement-trends/{date}")
    public List<GpsData> getLocationsByDate(@PathVariable String date) {
        return locationService.getLocationsByDate(date);
    }

    @GetMapping("/api/routes")
    public List<FrequentRoutes> getFrequentRoutes() {
        List<GpsData> gpsData = locationService.getAllLocations();
        return routeService.detectFrequentRoutes(gpsData);
    }

}
