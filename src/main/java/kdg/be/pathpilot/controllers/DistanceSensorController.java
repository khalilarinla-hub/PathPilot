package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.service.ObstacleService;
import kdg.be.pathpilot.service.SensorService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class DistanceSensorController {



    private ObstacleService obstacleService;

    public DistanceSensorController(ObstacleService obstacleService) {
        this.obstacleService = obstacleService;
    }

    @GetMapping("/distance")
    public String showData(Model model){
        // Get the latest distance from the serial reader service
        double latestDistance = obstacleService.getLatestDistance();
        model.addAttribute("distance", latestDistance);
        return "dataView";  // This corresponds to the Thymeleaf template name
    }



}
