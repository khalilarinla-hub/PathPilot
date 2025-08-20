/*
package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.repository.ObstacleRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ObstacleAnalysisServiceTest {
    @Autowired
    private ObstacleRepository obstacleRepository;

    LocalDateTime startDate = LocalDateTime.of(2025, 1, 1, 8, 0);
    LocalDateTime endDate = LocalDateTime.of(2025, 3, 31, 23, 59);

    LocalDateTime currentDate = startDate;
    Random random = new Random();

    @Test
    void setUp() {
        while (!currentDate.isAfter(endDate)) {
            int range = random.nextInt(11) + 5;
            for (int i = 0; i < range; i++) {
                int hour = random.nextInt(24);
                int minute = random.nextInt(60);
                int second = random.nextInt(60);

                LocalDateTime time = currentDate.plusHours(hour).plusMinutes(minute).plusSeconds(second);
                double distance = Math.round((random.nextDouble() * 4.5 + 0.5) * 100.0) / 100.0;

                Obstacle data = new Obstacle();
                data.setTime(time);
                data.setDistance(distance);
                obstacleRepository.save(data);
            }
            currentDate = currentDate.plusDays(1);
        }
    }

}*/
