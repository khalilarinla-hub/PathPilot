package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.Route;
import kdg.be.pathpilot.dto.FrequentRoutesDto;
import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.dto.RouteWithPathDto;

import java.util.List;

public interface RouteService {
    double calculateDistance(double lat1, double lon1, double lat2, double lon2);
    List<FrequentRoutesDto> detectFrequentRoutes(List<Route> routes);
    List<RouteWithPathDto> getFrequentRoutesForUser(int receiverId);
}
