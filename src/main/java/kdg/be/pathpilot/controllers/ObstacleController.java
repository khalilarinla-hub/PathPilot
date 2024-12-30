package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.dto.GpsDistanceDto;
import kdg.be.pathpilot.service.LocationServiceImp;
import kdg.be.pathpilot.service.ObstacleServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ObstacleController {
    @Autowired
    private ObstacleServiceImp obstacleService;
    private LocationServiceImp locationService;

    public ObstacleController(ObstacleServiceImp obstacleService, LocationServiceImp locationService) {
        this.obstacleService = obstacleService;
        this.locationService = locationService;
    }

    @PostMapping("/api/arduino")
    public ResponseEntity<String> addGpsDistanceData(@RequestBody GpsDistanceDto gpsDistanceDto) {
        if (gpsDistanceDto != null) {
            locationService.addGpsData(gpsDistanceDto.getLatitude(), gpsDistanceDto.getLongitude(), gpsDistanceDto.getTime());
            obstacleService.addObstacle(gpsDistanceDto.getDistance(), gpsDistanceDto.getTime());
            return ResponseEntity.ok("location recived");
        } else {
            System.out.println("no locaiton data");
            return ResponseEntity.badRequest().body("wrong location data");
        }
    }



    @GetMapping("/api/obstacles/number")
    public int getNumberOfObstacles() {
        return obstacleService.getNumberOfObstacles();
    }



    @GetMapping("/api/obstacles")
    public List<Obstacle> getAllObstacles() {
        return obstacleService.getAllObstacles();
    }

    @GetMapping("/api/obstacles/total-distance")
    public double getTotalDistance() {
        return obstacleService.getTotalDistance();
    }


}
