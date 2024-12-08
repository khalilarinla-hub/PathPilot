package kdg.be.pathpilot.controllers;


import kdg.be.pathpilot.service.ObstacleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {



    @GetMapping("/obstacle")
    public String index() {
        return "obstacles";
    }


}
