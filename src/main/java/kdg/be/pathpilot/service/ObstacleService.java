package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.Obstacle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ObstacleService {
    private final List<Obstacle> obstacles = new ArrayList<>();

    public void addObstacle(Obstacle obstacle) {
        obstacles.add(obstacle);
    }

    public int getNumberOfObstacles() {
        return obstacles.size();
    }

    public List<Obstacle> getAllObstacles() {
        return new ArrayList<>(obstacles);
    }

    public double getTotalDistance() {
        return obstacles.stream().mapToDouble(Obstacle::getDistance).sum();
    }
}
