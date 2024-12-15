package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.repository.ObstacleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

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


    public int getNumberOfObstacles() {
        return (int) obstacleRepository.count();
    }




    public List<Obstacle> getAllObstacles() {
        return obstacleRepository.findAll();

    }

    public double getTotalDistance() {
        return obstacles.stream().mapToDouble(Obstacle::getDistance).sum();
    }

    public double getLatestDistance(){
        double distance = obstacleRepository.findFirstByOrderByIdDesc().getDistance();
        return distance;

    }



    public List<Obstacle> getObstaclesForToday() {
        LocalDate today = LocalDate.now();
        return obstacleRepository.findAll().stream()
                .filter(obstacle -> obstacle.getTime().startsWith(today.toString()))
                .toList();
    }

    public double getAverageObstacleDistance() {
        List<Obstacle> obstacles = getObstaclesForToday();
        double average = obstacles.stream().mapToDouble(Obstacle::getDistance).average().orElse(0.0);

        // Round to 2 decimal places
        return roundToTwoDecimalPlaces(average);
    }


    private double roundToTwoDecimalPlaces(double value) {
        BigDecimal bd = BigDecimal.valueOf(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }









}
