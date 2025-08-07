package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.Route;
import kdg.be.pathpilot.dto.FrequentRoutesDto;
import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.repository.RouteRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;

@Service
public class RouteServiceImp implements RouteService {

    private final RouteRepository routeRepository;

    public RouteServiceImp(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    public List<Route> findByUserId(int userId) {
        return routeRepository.findByCareReceiverId(userId);
    }

    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth's radius in km
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c; // Distance in km
    }

/*    public List<List<GpsData>> groupByProximityAndTime(List<GpsData> data, double radius, int timeInterval) {
        List<List<GpsData>> clusters = new ArrayList<>();
        data.sort(Comparator.comparing(GpsData::getTime));

        for (GpsData gps : data) {
            boolean addedToCluster = false;
            for (List<GpsData> cluster : clusters) {
                GpsData last = cluster.getLast();

                if (calculateDistance(last.getLatitude(), last.getLongitude(), gps.getLatitude(), gps.getLongitude()) <= radius &&
                        Duration.between(last.getTime(), gps.getTime()).toMinutes() <= timeInterval) {
                    cluster.add(gps);
                    addedToCluster = true;
                    break;
                }
            }
            if (!addedToCluster) {
                List<GpsData> newCluster = new ArrayList<>();
                newCluster.add(gps);
                clusters.add(newCluster);
            }
        }
        return clusters;
    }*/

    @Override
    public List<FrequentRoutesDto> detectFrequentRoutes(List<Route> routes) {
        double radius = 0.1; // ~100 meters
        Map<String, FrequentRoutesDto> routeMap = new HashMap<>();

        for (Route route : routes) {
            List<GpsData> points = route.getGpsPoints();
            if (points == null || points.size() < 2) continue;

            points.sort(Comparator.comparing(GpsData::getTime));
            GpsData start = points.getFirst();
            GpsData end = points.getLast();

            boolean matched = false;

            for (FrequentRoutesDto existing : routeMap.values()) {
                if (calculateDistance(existing.getStartLatitude(), existing.getStartLongitude(), start.getLatitude(), start.getLongitude()) <= radius &&
                        calculateDistance(existing.getEndLatitude(), existing.getEndLongitude(), end.getLatitude(), end.getLongitude()) <= radius) {
                    existing.setFrequency(existing.getFrequency() + 1);
                    matched = true;
                    break;
                }
            }

            if (!matched) {
                String key = start.getLatitude() + "," + start.getLongitude() + "->" + end.getLatitude() + "," + end.getLongitude();
                routeMap.put(key, new FrequentRoutesDto(
                        start.getLatitude(), start.getLongitude(),
                        end.getLatitude(), end.getLongitude(),
                        1
                ));
            }
        }

        return new ArrayList<>(routeMap.values());
    }

/*    public List<FrequentRoutesDto> detectFrequentRoutes(List<GpsData> data) {
        double radius = 0.1; // 100 meters
        int timeInterval = 30; // 30 minutes

        List<List<GpsData>> clusters = groupByProximityAndTime(data, radius, timeInterval);
        Map<String, FrequentRoutesDto> routeMap = new HashMap<>();

        for (List<GpsData> cluster : clusters) {
            if (cluster.size() < 2) continue; // Skip clusters with insufficient data

            GpsData start = cluster.getFirst();
            GpsData end = cluster.getLast();

            String routeKey = start.getLatitude() + "," + start.getLongitude() + "->" + end.getLatitude() + "," + end.getLongitude();

            routeMap.putIfAbsent(routeKey, new FrequentRoutesDto(
                    start.getLatitude(), start.getLongitude(),
                    end.getLatitude(), end.getLongitude(),
                    0
            ));

            routeMap.get(routeKey).setFrequency(routeMap.get(routeKey).getFrequency() + 1);
        }

        return new ArrayList<>(routeMap.values());
    }*/

    @Override
    public List<FrequentRoutesDto> getFrequentRoutesForUser(int receiverId) {
        List<Route> routes = routeRepository.findByCareReceiverId(receiverId);
        return detectFrequentRoutes(routes);
    }

}
