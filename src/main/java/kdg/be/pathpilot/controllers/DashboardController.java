package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.GpsData;

import kdg.be.pathpilot.service.LocationService;
import kdg.be.pathpilot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private UserService userService;

    @Autowired
    private LocationService locationService;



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

    @GetMapping("/dashboard/movement")
    public String showMovementTrends(Model model) {
        List<GpsData> locationDataList = locationService.getAllLocations();

        List<String> timestamps = locationDataList.stream().map(GpsData::getTime).toList();
        List<Double> latitudeData = locationDataList.stream().map(GpsData::getLatitude).toList();
        List<Double> longitudeData = locationDataList.stream().map(GpsData::getLongitude).toList();

        model.addAttribute("timestamps", timestamps);
        model.addAttribute("latitudeData", latitudeData);
        model.addAttribute("longitudeData", longitudeData);

        return "movement";
    }


    @GetMapping("/dashboard/heatmap")
    public String showHeatmap(Model model) {
        List<GpsData> locationDataList = locationService.getAllLocations();

        List<Double> latitudeData = locationDataList.stream().map(GpsData::getLatitude).toList();
        List<Double> longitudeData = locationDataList.stream().map(GpsData::getLongitude).toList();

        model.addAttribute("latitudeData", latitudeData);
        model.addAttribute("longitudeData", longitudeData);

        return "heatmap";
    }

    @GetMapping("/dashboard/map")
    public String showMap() {
        return "map";

    }




}
