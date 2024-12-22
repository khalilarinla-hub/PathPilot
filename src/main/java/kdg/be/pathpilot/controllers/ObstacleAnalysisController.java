package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.service.ObstacleAnalysisService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("analysis")
public class ObstacleAnalysisController {

    private final ObstacleAnalysisService obstacleAnalysisService;

    public ObstacleAnalysisController(ObstacleAnalysisService obstacleAnalysisService) {
        this.obstacleAnalysisService = obstacleAnalysisService;
    }

    @GetMapping("/hourly-patterns")
    public String getHourlyPatterns(Model model) {
        List<Map<String, Object>> hourlyPatterns = obstacleAnalysisService.getHourlyPatterns();
        model.addAttribute("hourlyPatterns", hourlyPatterns);
        return "hourly-patterns"; // Thymeleaf view name
    }

    @GetMapping("/daily-patterns")
    public String getDailyPatterns(Model model) {
        List<Map<String, Object>> dailyPatterns = obstacleAnalysisService.getDailyPatterns();
        model.addAttribute("dailyPatterns", dailyPatterns);
        return "daily-patterns"; // Thymeleaf view name
    }

    @GetMapping("/correlation-analysis")
    public String getCorrelationAnalysis(Model model) {
        Map<String, Object> correlationData = obstacleAnalysisService.getCorrelationAnalysis();
        model.addAttribute("correlationData", correlationData);
        return "correlation-analysis"; // Thymeleaf view name
    }

    @GetMapping("/obstacle-report")
    public String getObstacleAnalysisReport(Model model) {
        Map<String, Object> obstacleData = obstacleAnalysisService.getObstacleAnalysisReport();
        model.addAttribute("obstacleData", obstacleData); // Pass data to the Thymeleaf template
        return "obstacle-report"; // Thymeleaf view name
    }
}
