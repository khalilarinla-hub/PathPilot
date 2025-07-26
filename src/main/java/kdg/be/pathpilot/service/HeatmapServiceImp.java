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
public class HeatmapServiceImp implements HeatmapService {
    @Autowired
    private GpsLocationRepository gpsDataRepository;

    @Autowired
    private ObstacleRepository obstacleRepository;

    @Override
    public List<GpsData> getMatchedGpsDataForCareReceiver(int receiverId) {
        List<GpsData> gpsDataList = gpsDataRepository.findByCareReceiverId(receiverId);
        List<Obstacle> obstacleList = obstacleRepository.findByCareReceiverId(receiverId);

        System.out.println("GPS Data List: " + gpsDataList);
        System.out.println("Obstacle List: " + obstacleList);

        List<GpsData> matchedGpsData = gpsDataList.stream()
                .filter(gpsData -> obstacleList.stream()
                        .anyMatch(obstacle -> obstacle.getTime() != null && obstacle.getTime().equals(gpsData.getTime())
                                && obstacle.getDistance() <= 10))
                .collect(Collectors.toList());

        System.out.println("Matched GPS Data: " + matchedGpsData);
        return matchedGpsData;
    }
}
