package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.repository.ObstacleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class ObstacleServiceImp implements ObstacleService{
    private final ObstacleRepository obstacleRepository;
    private final List<Obstacle> obstacles = new ArrayList<>();

    public ObstacleServiceImp(ObstacleRepository obstacleRepository) {
        this.obstacleRepository = obstacleRepository;
    }

    public Obstacle addObstacle(double distance, LocalDateTime time) {
        try {
            Obstacle newObstacle = new Obstacle();
            newObstacle.setDistance(distance);
            newObstacle.setTime(time);
            obstacleRepository.save(newObstacle);
            return newObstacle;
        } catch (Exception e) {
            System.err.println("Error adding obstacle: " + e.getMessage());
            return null;
        }
    }

    public int getNumberOfObstacles() {
        try {
            return (int) obstacleRepository.count();
        } catch (Exception e) {
            System.err.println("Error fetching obstacle count: " + e.getMessage());
            return 0;
        }
    }

    public double getTotalDistance() {
        try {
            return obstacles.stream().mapToDouble(Obstacle::getDistance).sum();
        } catch (Exception e) {
            System.err.println("Error calculating total distance: " + e.getMessage());
            return 0.0;
        }
    }

    public double getLatestDistance() {
        try {
            return obstacleRepository.findFirstByOrderByIdDesc().getDistance();
        } catch (Exception e) {
            System.err.println("Error fetching latest distance: " + e.getMessage());
            return 0.0;
        }
    }

    public List<Obstacle> getObstaclesForDate(LocalDate date) {
        try {
            return obstacleRepository.findAll().stream()
                    .filter(obstacle -> obstacle.getTime().toLocalDate().equals(date))
                    .toList();
        } catch (Exception e) {
            System.err.println("Error fetching obstacles for date: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public double getAverageObstacleDistanceForDate(LocalDate date) {
        try {
            List<Obstacle> obstacles = getObstaclesForDate(date);
            double average = obstacles.stream().mapToDouble(Obstacle::getDistance).average().orElse(0.0);

            // Round to 2 decimal places
            return roundToTwoDecimalPlaces(average);
        } catch (Exception e) {
            System.err.println("Error calculating average distance: " + e.getMessage());
            return 0.0;
        }
    }

    private double roundToTwoDecimalPlaces(double value) {
        try {
            BigDecimal bd = BigDecimal.valueOf(value);
            bd = bd.setScale(2, RoundingMode.HALF_UP);
            return bd.doubleValue();
        } catch (Exception e) {
            System.err.println("Error rounding value: " + e.getMessage());
            return 0.0;
        }
    }

    public Map<String, Integer> getAllObstacleTrends() {
        try {
            List<Obstacle> allObstacles = obstacleRepository.findAll();

            // Initialize hour ranges
            Map<String, Integer> hourRanges = new LinkedHashMap<>();
            hourRanges.put("00:00-06:00", 0);
            hourRanges.put("06:00-12:00", 0);
            hourRanges.put("12:00-18:00", 0);
            hourRanges.put("18:00-24:00", 0);

            // Group obstacles into hourly ranges
            for (Obstacle obstacle : allObstacles) {
                LocalDateTime time = obstacle.getTime();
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
        } catch (Exception e) {
            System.err.println("Error fetching obstacle trends: " + e.getMessage());
            return Collections.emptyMap();
        }
    }

    public Map<String, String> getBusiestAndLeastBusyHours() {
        try {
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
        } catch (Exception e) {
            System.err.println("Error fetching busiest and least busy hours: " + e.getMessage());
            return Collections.emptyMap();
        }
    }

    public List<Obstacle> getAllObstacles(int userId) {
        try {
            return obstacleRepository.findByUser_Id(userId);
        } catch (Exception e) {
            System.err.println("Error fetching all obstacles: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
