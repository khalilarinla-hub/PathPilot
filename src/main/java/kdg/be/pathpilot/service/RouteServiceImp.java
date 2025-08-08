package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.Route;
import kdg.be.pathpilot.dto.FrequentRoutesDto;
import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.dto.RouteWithPathDto;
import kdg.be.pathpilot.repository.RouteRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RouteServiceImp implements RouteService {

    private final RouteRepository routeRepository;

    public RouteServiceImp(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

/*    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth's radius in km
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c; // Distance in km
    }

    @Override
    public List<RouteWithPathDto> getFrequentRoutesForUser(int receiverId) {
        List<Route> routes = routeRepository.findByCareReceiverId(receiverId);
        List<RouteWithPathDto> routePaths = new ArrayList<>();

        for (Route route : routes) {
            List<GpsData> gpsPoints = route.getGpsPoints();
            if (gpsPoints == null || gpsPoints.size() < 2) continue;

            gpsPoints.sort(Comparator.comparing(GpsData::getTime));

            List<double[]> path = gpsPoints.stream()
                    .map(gps -> new double[]{gps.getLatitude(), gps.getLongitude()})
                    .collect(Collectors.toList());

            routePaths.add(new RouteWithPathDto(path, 1)); // Use actual frequency if available
        }

        return routePaths;
    }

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
    }*/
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

    @Override
    public List<RouteWithPathDto> getFrequentRoutesForUser(int receiverId) {
        List<Route> routes = routeRepository.findByCareReceiverId(receiverId);
        return detectFrequentRoutes(routes);
    }

    @Override
    public List<RouteWithPathDto> detectFrequentRoutes(List<Route> routes) {
        double radius = 0.1; // ~100 meters
        int minFrequency = 5;

        Map<String, List<List<GpsData>>> groupedRoutes = new HashMap<>();

        for (Route route : routes) {
            List<GpsData> points = route.getGpsPoints();
            if (points == null || points.size() < 2) continue;

            points.sort(Comparator.comparing(GpsData::getTime));
            GpsData start = points.getFirst();
            GpsData end = points.getLast();

            boolean matched = false;

            for (Map.Entry<String, List<List<GpsData>>> entry : groupedRoutes.entrySet()) {
                List<GpsData> existingPath = entry.getValue().get(0);
                GpsData refStart = existingPath.getFirst();
                GpsData refEnd = existingPath.getLast();

                if (calculateDistance(refStart.getLatitude(), refStart.getLongitude(), start.getLatitude(), start.getLongitude()) <= radius &&
                        calculateDistance(refEnd.getLatitude(), refEnd.getLongitude(), end.getLatitude(), end.getLongitude()) <= radius) {
                    entry.getValue().add(points);
                    matched = true;
                    break;
                }
            }

            if (!matched) {
                String key = start.getLatitude() + "," + start.getLongitude() + "->" + end.getLatitude() + "," + end.getLongitude();
                List<List<GpsData>> newGroup = new ArrayList<>();
                newGroup.add(points);
                groupedRoutes.put(key, newGroup);
            }
        }

        List<RouteWithPathDto> frequentRoutes = new ArrayList<>();

        for (List<List<GpsData>> group : groupedRoutes.values()) {
            if (group.size() >= minFrequency) {
                List<GpsData> path = group.get(0);
                List<double[]> latLngPath = path.stream()
                        .map(gps -> new double[]{gps.getLatitude(), gps.getLongitude()})
                        .collect(Collectors.toList());

                frequentRoutes.add(new RouteWithPathDto(latLngPath, group.size()));
            }
        }

        return frequentRoutes;
    }

}
