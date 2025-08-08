package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.dto.GpsDistanceDto;
import kdg.be.pathpilot.service.LocationServiceImp;
import kdg.be.pathpilot.service.ObstacleServiceImp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ObstacleController {

    private final ObstacleServiceImp obstacleService;
    private final LocationServiceImp locationService;

    public ObstacleController(ObstacleServiceImp obstacleService, LocationServiceImp locationService) {
        this.obstacleService = obstacleService;
        this.locationService = locationService;
    }

    @PostMapping("/api/arduino")
    public ResponseEntity<String> addGpsDistanceData(@RequestBody GpsDistanceDto data) {
        if (data != null) {
            locationService.addGpsData(data.getLatitude(), data.getLongitude(), data.getTime(), data.getSmartStickId(), data.isStartFlag());
            obstacleService.addObstacle(data.getDistance(), data.getTime(), data.getSmartStickId());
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
