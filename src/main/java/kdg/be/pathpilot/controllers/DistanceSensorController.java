package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.service.ObstacleService;
import kdg.be.pathpilot.domain.Obstacle;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.stream.IntStream;


import java.util.List;

@Controller
public class DistanceSensorController {



    private final ObstacleService obstacleService;

    public DistanceSensorController(ObstacleService obstacleService) {
        this.obstacleService = obstacleService;
    }





    @GetMapping("/dashboard/obstacle-history")
    public String showData(Model model){
        // Get the latest distance from the serial reader service
        double latestDistance = obstacleService.getLatestDistance();
        int totalObstacles = obstacleService.getNumberOfObstacles();

        // Get all obstacles and prepare data for the chart
        List<Obstacle> obstacles = obstacleService.getAllObstacles();
        List<Double> distances = obstacles.stream().map(Obstacle::getDistance).toList();
        List<String> labels = IntStream.range(1, distances.size() + 1)
                .mapToObj(i -> "Obstacle " + i)
                .toList();

//        System.out.println("Labels: " + labels);
//        System.out.println("Distances: " + distances);

        model.addAttribute("latestDistance", latestDistance);
        model.addAttribute("totalObstacles", totalObstacles);
        model.addAttribute("obstacleLabels", labels);
        model.addAttribute("obstacleData", distances);
        return "obstacle-history";  // This corresponds to the Thymeleaf template name
    }



}
