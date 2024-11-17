package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.GpsLocation;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("gps")
public class GpsController {

    @Autowired
    private GpsLocationRepository gpsLocationRepository;

    private GpsLocation currentLocation = new GpsLocation(51.2194, 4.4025);

    @GetMapping
    public String showMap(Model model) {
        // deafult Antwerp
        double latitude = currentLocation != null ? currentLocation.getLatitude() : 51.2194;
        double longitude = currentLocation != null ? currentLocation.getLongitude() : 4.4025;

        model.addAttribute("latitude", latitude);
        model.addAttribute("longitude", longitude);
        return "mapgps";
    }


    @PostMapping("/update-location")
    @ResponseBody
    public String updateLocation(@RequestBody GpsLocation location) {
        currentLocation = location;
        gpsLocationRepository.save(location); // db
        return "Location updated";
    }

    @GetMapping("/location")
    @ResponseBody
    public GpsLocation getLocation(){
        return currentLocation;
    }
}
