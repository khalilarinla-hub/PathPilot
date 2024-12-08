package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.service.ObstacleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

import java.util.List;

@Controller
public class DashboardController {
    private final ObstacleService obstacleService;

   @Autowired
    public DashboardController(ObstacleService obstacleService) {
        this.obstacleService = obstacleService;
    }

    @GetMapping("/obstacle-history")
    public String showObstacleHistory(Model model) {
        double latestDistance = obstacleService.getLatestDistance();
        int totalObstacles = obstacleService.getTotalObstacles();

        // Debug logs to ensure values are being passed correctly
        System.out.println("Latest Distance: " + latestDistance);
        System.out.println("Total Obstacles: " + totalObstacles);

        model.addAttribute("latestDistance", latestDistance);
        model.addAttribute("totalObstacles", totalObstacles);
        model.addAttribute("obstacleData", obstacleService.getAllObstaclesForChart());
        return "obstacle-history";
    }
    @GetMapping("/dashboard")
    public String showDashboard(Model model,Authentication authentication){
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String username = userDetails.getUsername();
        model.addAttribute("username", username);
        return "dashboard";
    }
}
