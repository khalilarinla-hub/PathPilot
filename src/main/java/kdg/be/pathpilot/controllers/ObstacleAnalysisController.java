package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.service.ObstacleAnalysisService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Controller
public class ObstacleAnalysisController {

/*    private final ObstacleAnalysisService obstacleAnalysisService;

    public ObstacleAnalysisController(ObstacleAnalysisService obstacleAnalysisService) {
        this.obstacleAnalysisService = obstacleAnalysisService;
    }

    @GetMapping("/report")
    public String getCombinedAnalysis(Model model) {
        Map<String, Object> obstacleData = obstacleAnalysisService.getObstacleAnalysisReport();
        Map<String, Object> correlationData = obstacleAnalysisService.getCorrelationAnalysis();

        model.addAttribute("obstacleData", obstacleData);
        model.addAttribute("correlationData", correlationData);
        return "analysis-report"; // Thymeleaf view name
    }*/
/*    @GetMapping("/correlation-analysis")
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
    }*/
}
