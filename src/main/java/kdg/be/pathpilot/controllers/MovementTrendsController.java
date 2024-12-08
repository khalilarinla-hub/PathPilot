package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class MovementTrendsController {

    @Autowired
    private LocationService locationService;

   // @GetMapping("/movement-trends")
   // public ResponseEntity<List<GpsData>> getMovementTrends() {
      //  List<GpsData> movementTrends = locationService.getAllGpsData();
     //   return ResponseEntity.ok(movementTrends);
    //}


    @GetMapping("/movement")
    public String showMovement(){
        return "movement-trends";
    }
}
