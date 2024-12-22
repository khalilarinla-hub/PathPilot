package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.FrequentRoutes;
import kdg.be.pathpilot.domain.GpsData;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;

@Service
public class RouteService {

    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        try {
            final int R = 6371; // Earth's radius in km
            double latDistance = Math.toRadians(lat2 - lat1);
            double lonDistance = Math.toRadians(lon2 - lon1);
            double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                    + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                    * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
            double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
            return R * c; // Distance in km
        } catch (Exception e) {
            System.err.println("Error calculating distance: " + e.getMessage());
            return 0.0;
        }
    }

    public List<List<GpsData>> groupByProximityAndTime(List<GpsData> data, double radius, int timeInterval) {
        List<List<GpsData>> clusters = new ArrayList<>();
        try {
            Collections.sort(data, Comparator.comparing(GpsData::getTime));

            for (GpsData gps : data) {
                boolean addedToCluster = false;
                for (List<GpsData> cluster : clusters) {
                    GpsData last = cluster.get(cluster.size() - 1);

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
        } catch (Exception e) {
            System.err.println("Error grouping GPS data: " + e.getMessage());
        }
        return clusters;
    }

    public List<FrequentRoutes> detectFrequentRoutes(List<GpsData> data) {
        double radius = 0.1; // 100 meters
        int timeInterval = 30; // 30 minutes

        try {
            List<List<GpsData>> clusters = groupByProximityAndTime(data, radius, timeInterval);
            Map<String, FrequentRoutes> routeMap = new HashMap<>();

            for (List<GpsData> cluster : clusters) {
                if (cluster.size() < 2) continue; // Skip clusters with insufficient data

                GpsData start = cluster.get(0);
                GpsData end = cluster.get(cluster.size() - 1);

                String routeKey = start.getLatitude() + "," + start.getLongitude() + "->" + end.getLatitude() + "," + end.getLongitude();

                routeMap.putIfAbsent(routeKey, new FrequentRoutes(
                        start.getLatitude(), start.getLongitude(),
                        end.getLatitude(), end.getLongitude(),
                        0
                ));

                routeMap.get(routeKey).setFrequency(routeMap.get(routeKey).getFrequency() + 1);
            }

            return new ArrayList<>(routeMap.values());
        } catch (Exception e) {
            System.err.println("Error detecting frequent routes: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
