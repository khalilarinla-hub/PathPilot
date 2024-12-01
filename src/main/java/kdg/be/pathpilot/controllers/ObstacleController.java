package kdg.be.pathpilot.controllers;


import com.fasterxml.jackson.core.JsonParser;
import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.service.ObstacleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ObstacleController {
    @Autowired
    private ObstacleService obstacleService;

    @GetMapping("/api/obstacles/number")
    public int getNumberOfObstacles() {
        return obstacleService.getNumberOfObstacles();
    }

    @PostMapping("/api/obstacles")
    public void addObstacle(@RequestBody Obstacle obstacle) {
        obstacleService.addObstacle(obstacle.getDistance());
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
