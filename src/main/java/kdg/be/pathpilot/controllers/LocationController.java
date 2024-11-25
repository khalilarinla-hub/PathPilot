package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.LocationData;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    private LocationData latestLocation;

    @PostMapping
    public ResponseEntity<String> receiveLocation(@RequestBody LocationData locationData) {
        if (locationData != null) {
            latestLocation = locationData;
            return ResponseEntity.ok("location recived");
        } else {
            System.out.println("no locaiton data");
            return ResponseEntity.badRequest().body("wrong location data");
        }
    }

    @GetMapping("/latest")
    public ResponseEntity<LocationData> getLatestLocation() {
        if (latestLocation != null) {
            return ResponseEntity.ok(latestLocation);
        } else {
            System.out.println("no latest data");
            return ResponseEntity.ok(new LocationData());
        }
    }}
