package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.Obstacle;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface ObstacleService {
    Obstacle addObstacle(double distance, LocalDateTime time, String serialNumber);
    int getNumberOfObstacles();
    List<Obstacle> getAllObstacles(int userId);
    Map<String, String> getBusiestAndLeastBusyHours();
    Map<String, Integer> getAllObstacleTrends();
    double getAverageObstacleDistanceForUserAndDate(int userId,LocalDate date);
    List<Obstacle> getObstaclesForUserAndDate(int userId,LocalDate date);
    double getLatestDistance();
    double getTotalDistance();
    Map<String, Integer> getObstacleTrendsForUser(int userId);




}
