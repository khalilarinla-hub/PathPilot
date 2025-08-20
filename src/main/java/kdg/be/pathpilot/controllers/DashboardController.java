package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.CareReceiver;
import kdg.be.pathpilot.domain.EmergencyEvent;
import kdg.be.pathpilot.domain.GpsData;

import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    private UserService userService;

    @Autowired
    private CareReceiverService careReceiverService;

    @Autowired
    private EmergencyService emergencyService;

    @Autowired
    private LocationService locationService;

    @Autowired
    private HeatmapService heatmapService;

    @Autowired
    private ObstacleService obstacleService;

    @Autowired
    private ObstacleAnalysisService obstacleAnalysisService;

    private CareReceiver receiver;

    private static final Logger logger = LoggerFactory.getLogger(DashboardController.class);

    @GetMapping("/dashboard")
    public String showReceiverDashboard(@RequestParam("receiverId") int receiverId, Model model) {
        CareReceiver receiver = careReceiverService.findById(receiverId);
        if (receiver == null) {
            return "error"; // or custom error page
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated() && !"anonymousUser".equals(authentication.getName())) {
            model.addAttribute("loggedUser", authentication.getName());
        }

        model.addAttribute("smartStickId", receiver.getSmartStick().getId());
        model.addAttribute("receiver", receiver);
        return "dashboard";
    }

    @GetMapping("/dashboard/emergency-events")
    public String getEmergencyEvents(@RequestParam("receiverId") int receiverId, Model model){
        CareReceiver receiver = careReceiverService.findById(receiverId);
        List<EmergencyEvent> emList = emergencyService.getAllEmergenciesForCareReceiver(receiverId);
        model.addAttribute("emergencyList", emList);
        model.addAttribute("receiver", receiver);
        return "emergency_events";

    }

    @GetMapping("/caregiver")
    public String caregiverHome(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
            logger.warn("Unauthorized access attempt to /caregiver");
            return "redirect:/login";
        }

        String username = authentication.getName();
        CareGiver caregiver = (CareGiver) userService.findByUsername(username);

        model.addAttribute("caregiverName", caregiver.getName());
        model.addAttribute("receivers", caregiver.getAssistedUsers());

        return "caregiver";
    }

    @GetMapping("/dashboard/movement-trends")
    public String showMovementTrends(@RequestParam("receiverId") int receiverId,
                                     @RequestParam(value = "date", required = false) String date,
                                     Model model) {
        LocalDate selectedDate = (date != null && !date.isEmpty()) ? LocalDate.parse(date) : LocalDate.now();

        CareReceiver receiver = careReceiverService.findById(receiverId);
        if (receiver == null) {
            return "error";
        }

        var gpsPoints = locationService.getLocationsForUserAndDate(receiverId, selectedDate);
        var coords = gpsPoints.stream()
                .map(g -> Map.of("latitude", g.getLatitude(), "longitude", g.getLongitude()))
                .toList();

        model.addAttribute("receiver", receiver);
        model.addAttribute("selectedDate", selectedDate);
        model.addAttribute("gpsData", coords);
//        model.addAttribute("latitudeData", gpsPoints.stream().map(gps -> gps.getLatitude()).toArray());
//        model.addAttribute("longitudeData", gpsPoints.stream().map(gps -> gps.getLongitude()).toArray());
        return "movement-trends";
    }



    @GetMapping("/dashboard/frequent-routes")
    public String showFrequentRoutes(@RequestParam("receiverId") int receiverId, Model model) {
        logger.info("Accessing frequent routes page for receiverId: {}", receiverId);
        receiver = careReceiverService.findById(receiverId);
        model.addAttribute("receiver", receiver);
        return "frequent-routes";
    }

    @GetMapping("/dashboard/heatmap")
    public String showHeatmap(@RequestParam("receiverId") int receiverId,Model model) {
        try {
            logger.info("Accessing heatmap page");
            receiver = careReceiverService.findById(receiverId);
            var matchedGpsData = heatmapService.getMatchedGpsDataForCareReceiver(receiverId);
            model.addAttribute("receiver", receiver);
            model.addAttribute("latitudeData", matchedGpsData.stream().map(GpsData::getLatitude).toArray(Double[]::new));
            model.addAttribute("longitudeData", matchedGpsData.stream().map(GpsData::getLongitude).toArray(Double[]::new));
            return "heatmap";
        } catch (Exception e) {
            logger.error("Error generating heatmap data: {}", e.getMessage());
            return "error";
        }
    }

    @GetMapping("/dashboard/map")
    public String showMap(@RequestParam("receiverId") int receiverId,Model model) {
        receiver = careReceiverService.findById(receiverId);
        model.addAttribute("receiver", receiver);
        logger.info("Accessing map page");
        return "map";
    }

    @GetMapping("/dashboard/stats")
    public String statsPage(@RequestParam("receiverId") int receiverId, String date, Model model) {
        try {
            logger.info("Accessing stats page for date: {}", date != null ? date : "Today");
            LocalDate selectedDate = (date != null && !date.isEmpty()) ? LocalDate.parse(date) : LocalDate.now();

            receiver = careReceiverService.findById(receiverId);

            // Obstacle Stats
            model.addAttribute("totalObstacles", obstacleService.getObstaclesForUserAndDate(receiverId,selectedDate).size());
            model.addAttribute("averageObstacleDistance", obstacleService.getAverageObstacleDistanceForUserAndDate(receiverId,selectedDate));

            // Travel Stats
            model.addAttribute("travelDistance", locationService.getTotalDistanceTraveledForUserAndDate(receiverId,selectedDate));
            model.addAttribute("walkDuration", locationService.getWalkDurationForUserAndDate(receiverId,selectedDate));
            model.addAttribute("startStreet", locationService.getStartStreetForUserAndDate(receiverId,selectedDate));
            model.addAttribute("endStreet", locationService.getEndStreetForUserAndDate(receiverId,selectedDate));

            // Add selected date to model for display
            model.addAttribute("receiver", receiver);
            model.addAttribute("selectedDate", selectedDate);

            Map<String, Integer> trends = obstacleService.getAllObstacleTrends();
            model.addAttribute("obstacleTrends", trends);

            Map<String, String> busiestAndLeastBusy = obstacleService.getBusiestAndLeastBusyHours();
            model.addAttribute("busiestHour", busiestAndLeastBusy.get("busiest"));
            model.addAttribute("leastBusyHour", busiestAndLeastBusy.get("leastBusy"));

            return "stats";
        } catch (Exception e) {
            logger.error("Error retrieving stats: {}", e.getMessage());
            return "error";
        }
    }


    @GetMapping("/dashboard/stats/trends")
    @ResponseBody
    public Map<String, Integer> obstacleTrends(@RequestParam(required = false) Integer receiverId, Model model) {
        model.addAttribute("receiver", receiver);
        if (receiverId == null) {
            return obstacleService.getAllObstacleTrends();
        }
        return obstacleService.getObstacleTrendsForUser(receiverId);
    }



    @GetMapping("/dashboard/report")
    public String getCombinedAnalysis(Model model) {

        // Get logged-in caregiver
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
            logger.warn("Unauthorized access attempt to /dashboard/report");
            return "redirect:/login";
        }

        String username = authentication.getName();
        CareGiver caregiver = (CareGiver) userService.findByUsername(username);

        if (caregiver == null) {
            logger.error("No caregiver found for username: {}", username);
            return "redirect:/login"; // Or show a custom error page
        }

        int careGiverId = caregiver.getId();
        logger.info("Fetching analysis data for CareGiver ID: {}", careGiverId);

        // Safe default maps in case service calls fail
        Map<String, Object> obstacleData = Collections.emptyMap();
        Map<String, Object> correlationData = Collections.emptyMap();

        try {
            obstacleData = obstacleAnalysisService.getObstacleReport(careGiverId);
        } catch (Exception e) {
            logger.error("Failed to fetch obstacle report for CareGiver ID: {}", careGiverId, e);
        }

        try {
            correlationData = obstacleAnalysisService.getCorrelationAnalysis(careGiverId);
        } catch (Exception e) {
            logger.error("Failed to fetch correlation analysis for CareGiver ID: {}", careGiverId, e);
        }

        // Pass data to view
        model.addAttribute("obstacleData", obstacleData);
        model.addAttribute("correlationData", correlationData);
        model.addAttribute("caregiverId", careGiverId);

        return "analysis-report";
    }


    @GetMapping("/dashboard/emergency")
    public String showEmergency(Model model) {

        return "emergency";
    }

}
