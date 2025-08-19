package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.EmergencyEvent;
import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.domain.SmartStick;
import kdg.be.pathpilot.dto.GpsDistanceDto;
import kdg.be.pathpilot.service.EmergencyService;
import kdg.be.pathpilot.service.LocationServiceImp;
import kdg.be.pathpilot.service.ObstacleServiceImp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ObstacleController {

    private final ObstacleServiceImp obstacleService;
    private final LocationServiceImp locationService;
    private final EmergencyService emergencyService;

    public ObstacleController(ObstacleServiceImp obstacleService, LocationServiceImp locationService, EmergencyService emergencyService) {
        this.obstacleService = obstacleService;
        this.locationService = locationService;
        this.emergencyService = emergencyService;
    }

    @PostMapping("/api/arduino")
    public ResponseEntity<String> addGpsDistanceData(@RequestBody GpsDistanceDto data) {
        if (data != null) {
            // Save location and obstacle data
            locationService.addGpsData(data.getLatitude(), data.getLongitude(), data.getTime(), data.getSerialNumber(), data.isStartFlag());
            obstacleService.addObstacle(data.getDistance(), data.getTime(), data.getSerialNumber());

            // Check if this is an emergency trigger
            if (data.isEmergencyTrigger()) {
                try {
                    int stickId = emergencyService.getStickBySerialNum(data.getSerialNumber()).getId();
                    EmergencyEvent emergency = emergencyService.createEmergencyFromLatestGps(stickId);
                    System.out.println("Emergency created: " + emergency.getId());
                } catch (Exception e) {
                    System.err.println("Failed to create emergency event: " + e.getMessage());
                    // Don't fail the main request if emergency creation fails
                }
            }


            return ResponseEntity.ok("location received");
        } else {
            System.out.println("no location data");
            return ResponseEntity.badRequest().body("wrong location data");
        }
    }

    @GetMapping("/api/obstacles/number")
    public int getNumberOfObstacles() {
        return obstacleService.getNumberOfObstacles();
    }


    @GetMapping("/api/obstacles")
    public List<Obstacle> getAllObstacles(@RequestParam("userId") int userId) {
        return obstacleService.getAllObstacles(userId);
    }

    @GetMapping("/api/obstacles/total-distance")
    public double getTotalDistance() {
        return obstacleService.getTotalDistance();
    }


}
