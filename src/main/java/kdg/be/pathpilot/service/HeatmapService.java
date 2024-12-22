package kdg.be.pathpilot.service;


import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import kdg.be.pathpilot.repository.ObstacleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HeatmapService {
    @Autowired
    private GpsLocationRepository gpsDataRepository;

    @Autowired
    private ObstacleRepository obstacleRepository;

    public List<GpsData> getMatchedGpsData() {
        try {
            List<GpsData> gpsDataList = gpsDataRepository.findAll();
            List<Obstacle> obstacleList = obstacleRepository.findAll();

            return gpsDataList.stream()
                    .filter(gpsData -> obstacleList.stream()
                            .anyMatch(obstacle -> obstacle.getTime() != null
                                    && obstacle.getTime().equals(gpsData.getTime())
                                    && obstacle.getDistance() <= 10))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error while retrieving matched GPS data", e);
        }
    }
}
