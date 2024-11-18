package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.domain.GpsData;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gps")
public class GpsController {

    @PostMapping("/location")
    public String receiveGpsLocation(@RequestBody GpsData gpsData) {
        System.out.println("Received GPS Data: " + gpsData);
        return "redirect:/gps/map?lat=" + gpsData.getLatitude() + "&lon=" + gpsData.getLongitude() + "&time=" + gpsData.getTime();
    }

    @GetMapping("/map")
    public String showMap(@RequestParam("lat") double latitude,
                          @RequestParam("lon") double longitude,
                          @RequestParam("time") String time,
                          Model model) {
        model.addAttribute("latitude", latitude);
        model.addAttribute("longitude", longitude);
        model.addAttribute("time", time);  // Add the time attribute
        return "map"; // Return the map view
    }
}
