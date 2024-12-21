package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.domain.Obstacle;

import kdg.be.pathpilot.service.HeatmapService;
import kdg.be.pathpilot.service.LocationService;
import kdg.be.pathpilot.service.ObstacleService;
import kdg.be.pathpilot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class DashboardController {


    @Autowired
    private UserService userService;

    @Autowired
    private LocationService locationService;

    @Autowired
    private HeatmapService heatmapService;

    @Autowired
    private ObstacleService obstacleService;



    @GetMapping("/dashboard")
    public String showDashboard(Model model){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
            return "redirect:/login"; // Redirect to login page if not authenticated
        }
        String username = authentication.getName();

        model.addAttribute("username", username);

        return "dashboard";
    }

    @GetMapping("/dashboard/movement-trends")
    public String showMovementTrends() {
/*        List<GpsData> locationDataList = locationService.getAllLocations();

        List<LocalDateTime> timestamps = locationDataList.stream().map(GpsData::getTimeStamp).toList();
        List<Double> latitudeData = locationDataList.stream().map(GpsData::getLatitude).toList();
        List<Double> longitudeData = locationDataList.stream().map(GpsData::getLongitude).toList();

        model.addAttribute("timestamps", timestamps);
        model.addAttribute("latitudeData", latitudeData);
        model.addAttribute("longitudeData", longitudeData);*/
        return "movement-trends";
    }
    @GetMapping("/dashboard/frequent-routes")
    public String showFrequentRoutes() {
        return "frequent-routes";
    }

    @GetMapping("/dashboard/heatmap")
    public String showHeatmap(Model model) {
        List<GpsData> matchedGpsData = heatmapService.getMatchedGpsData();
        model.addAttribute("latitudeData", matchedGpsData.stream().map(GpsData::getLatitude).toArray());
        model.addAttribute("longitudeData", matchedGpsData.stream().map(GpsData::getLongitude).toArray());


        return "heatmap";
    }

    @GetMapping("/dashboard/map")
    public String showMap() {
        return "map";

    }


    @GetMapping("/dashboard/stats")
    public String statsPage(
            @RequestParam(required = false) String date,
            Model model
    ) {
        // Parse the date or use today's date as default
        LocalDate selectedDate = (date != null && !date.isEmpty())
                ? LocalDate.parse(date)
                : LocalDate.now();

        // Obstacle Stats
        model.addAttribute("totalObstacles", obstacleService.getObstaclesForDate(selectedDate).size());
        model.addAttribute("averageObstacleDistance", obstacleService.getAverageObstacleDistanceForDate(selectedDate));

        // Travel Stats
        model.addAttribute("travelDistance", locationService.getTotalDistanceTraveledForDate(selectedDate));
        model.addAttribute("walkDuration", locationService.getWalkDurationForDate(selectedDate));
        model.addAttribute("startStreet", locationService.getStartStreetForDate(selectedDate));
        model.addAttribute("endStreet", locationService.getEndStreetForDate(selectedDate));

        // Add selected date to model for display
        model.addAttribute("selectedDate", selectedDate);

        Map<String, Integer> trends = obstacleService.getAllObstacleTrends();
        model.addAttribute("obstacleTrends", trends);

        Map<String, String> busiestAndLeastBusy = obstacleService.getBusiestAndLeastBusyHours();
        model.addAttribute("busiestHour", busiestAndLeastBusy.get("busiest"));
        model.addAttribute("leastBusyHour", busiestAndLeastBusy.get("leastBusy"));

        return "stats";
    }

    @GetMapping("/dashboard/stats/trends")
    @ResponseBody
    public Map<String, Integer> getObstacleTrends() {
        return obstacleService.getAllObstacleTrends();


    }

}

