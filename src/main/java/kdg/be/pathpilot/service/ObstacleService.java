package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.repository.ObstacleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Service
public class ObstacleService {
    private final ObstacleRepository obstacleRepository;
    private final List<Obstacle> obstacles = new ArrayList<>();

    public ObstacleService(ObstacleRepository obstacleRepository) {
        this.obstacleRepository = obstacleRepository;
    }

    public Obstacle addObstacle(double distance, LocalDateTime time) {
        Obstacle newObstacle = new Obstacle();
        newObstacle.setDistance(distance);
        newObstacle.setTime(time);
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
                .filter(obstacle -> obstacle.getTime().toLocalDate().equals(date))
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



    public Map<String, Integer> getAllObstacleTrends() {
        List<Obstacle> allObstacles = obstacleRepository.findAll();

        // Initialize hour ranges
        Map<String, Integer> hourRanges = new LinkedHashMap<>();
        hourRanges.put("00:00-06:00", 0);
        hourRanges.put("06:00-12:00", 0);
        hourRanges.put("12:00-18:00", 0);
        hourRanges.put("18:00-24:00", 0);

        // Group obstacles into hourly ranges
        for (Obstacle obstacle : allObstacles) {
            LocalDateTime time = obstacle.getTime(); // Assuming time is stored as "yyyy-MM-dd HH:mm:ss"
            int hour = time.getHour();

            if (hour >= 0 && hour < 6) {
                hourRanges.put("00:00-06:00", hourRanges.get("00:00-06:00") + 1);
            } else if (hour >= 6 && hour < 12) {
                hourRanges.put("06:00-12:00", hourRanges.get("06:00-12:00") + 1);
            } else if (hour >= 12 && hour < 18) {
                hourRanges.put("12:00-18:00", hourRanges.get("12:00-18:00") + 1);
            } else if (hour >= 18 && hour < 24) {
                hourRanges.put("18:00-24:00", hourRanges.get("18:00-24:00") + 1);
            }
        }

        return hourRanges;
    }

    // Get busiest and least busy hours
    public Map<String, String> getBusiestAndLeastBusyHours() {
        Map<String, Integer> trends = getAllObstacleTrends();
        int max = trends.values().stream().max(Integer::compareTo).orElse(0);
        int min = trends.values().stream().min(Integer::compareTo).orElse(0);

        String busiest = trends.entrySet().stream()
                .filter(entry -> entry.getValue() == max)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse("No data");

        String leastBusy = trends.entrySet().stream()
                .filter(entry -> entry.getValue() == min)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse("No data");

        Map<String, String> result = new HashMap<>();
        result.put("busiest", busiest);
        result.put("leastBusy", leastBusy);

        return result;
    }






}
