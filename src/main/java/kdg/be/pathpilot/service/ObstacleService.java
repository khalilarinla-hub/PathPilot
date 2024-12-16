package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.repository.ObstacleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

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




    public List<Obstacle> getObstaclesForDate(LocalDate date) {
        return obstacleRepository.findAll().stream()
                .filter(obstacle -> obstacle.getTime().startsWith(date.toString()))
                .toList();
    }

    public double getAverageObstacleDistanceForDate(LocalDate date) {
        List<Obstacle> obstacles = getObstaclesForDate(date);
        double average = obstacles.stream().mapToDouble(Obstacle::getDistance).average().orElse(0.0);

        // Round to 2 decimal places
        return roundToTwoDecimalPlaces(average);
    }



    private double roundToTwoDecimalPlaces(double value) {
        BigDecimal bd = BigDecimal.valueOf(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }



    public Map<String, Integer> getObstacleTrendsForDay(LocalDate date) {
        List<Obstacle> obstaclesForDay = obstacleRepository.findAll().stream()
                .filter(obstacle -> obstacle.getTime().startsWith(date.toString()))
                .toList();

        // Define time ranges
        Map<String, Integer> trends = new HashMap<>();
        trends.put("00:00-06:00", 0);
        trends.put("06:00-12:00", 0);
        trends.put("12:00-18:00", 0);
        trends.put("18:00-24:00", 0);

        // Categorize obstacles into time ranges
        for (Obstacle obstacle : obstaclesForDay) {
            String time = obstacle.getTime().split(" ")[1];
            LocalTime obstacleTime = LocalTime.parse(time);

            if (obstacleTime.isBefore(LocalTime.of(6, 0))) {
                trends.put("00:00-06:00", trends.get("00:00-06:00") + 1);
            } else if (obstacleTime.isBefore(LocalTime.of(12, 0))) {
                trends.put("06:00-12:00", trends.get("06:00-12:00") + 1);
            } else if (obstacleTime.isBefore(LocalTime.of(18, 0))) {
                trends.put("12:00-18:00", trends.get("12:00-18:00") + 1);
            } else {
                trends.put("18:00-24:00", trends.get("18:00-24:00") + 1);
            }
        }

        return trends;
    }









}
