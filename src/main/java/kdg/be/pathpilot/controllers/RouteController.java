package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.dto.FrequentRoutesDto;
import kdg.be.pathpilot.dto.RouteWithPathDto;
import kdg.be.pathpilot.service.RouteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/routes")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @GetMapping("/frequent/{receiverId}")
    public ResponseEntity<List<RouteWithPathDto>> getFrequentRoutes(@PathVariable int receiverId) {
        List<RouteWithPathDto> frequentRoutes = routeService.getFrequentRoutesForUser(receiverId);
        return ResponseEntity.ok(frequentRoutes);
    }
}
