package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.service.LocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping
    public ResponseEntity<String> addGpsData(@RequestBody GpsData gpsData) {
        if (gpsData != null) {
             locationService.addGpsData(gpsData.getLatitude(), gpsData.getLongitude(), gpsData.getTime());
            return ResponseEntity.ok("location received");
        } else {
            System.out.println("no location data");
            return ResponseEntity.badRequest().body("wrong location data");
        }
    }


    @GetMapping("/latest")
    public ResponseEntity<GpsData> getLatestLocation() {
        if (locationService.getLatestLocation() != null) {
            return ResponseEntity.ok(locationService.getLatestLocation());
        } else {
            System.out.println("no latest data");
            return ResponseEntity.ok(new GpsData());
        }
    }}
