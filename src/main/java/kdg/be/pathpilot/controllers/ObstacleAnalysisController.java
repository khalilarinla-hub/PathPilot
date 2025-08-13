package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.service.ObstacleAnalysisService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/obstacle-analysis")
public class ObstacleAnalysisController {

    private final ObstacleAnalysisService obstacleAnalysisService;

    public ObstacleAnalysisController(ObstacleAnalysisService obstacleAnalysisService) {
        this.obstacleAnalysisService = obstacleAnalysisService;
    }

    @GetMapping("/correlation")
    public ResponseEntity<Map<String, Object>> getCorrelationAnalysis(
            @RequestParam int caregiverId) {

        return ResponseEntity.ok(obstacleAnalysisService.getCorrelationAnalysis(caregiverId));
    }

    @GetMapping("/report")
    public ResponseEntity<Map<String, Object>> getObstacleReport(
            @RequestParam int caregiverId) {

        return ResponseEntity.ok(obstacleAnalysisService.getObstacleReport(caregiverId));
    }

}
