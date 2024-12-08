package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.repository.ObstacleRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ObstacleService {
    private final ObstacleRepository obstacleRepository;
    private final List<Obstacle> obstacles = new ArrayList<>();

    public ObstacleService(ObstacleRepository obstacleRepository) {
        this.obstacleRepository = obstacleRepository;
    }

    public Obstacle addObstacle(double distance) {
        Obstacle newObstacle = new Obstacle();
        newObstacle.setDistance(distance);
        obstacleRepository.save(newObstacle);
        return newObstacle;
    }

//    public int getNumberOfObstacles() {
//        return obstacles.size();
//    }

    public int getNumberOfObstacles() {
        return (int) obstacleRepository.count();
    }




    public List<Obstacle> getAllObstacles() {
        List<Obstacle> obstacles = obstacleRepository.findAll();
        return obstacles;
    }

    public double getTotalDistance() {
        return obstacles.stream().mapToDouble(Obstacle::getDistance).sum();
    }

    public double getLatestDistance(){
        double distance = obstacleRepository.findFirstByOrderByIdDesc().getDistance();
        return distance;

    }






}
