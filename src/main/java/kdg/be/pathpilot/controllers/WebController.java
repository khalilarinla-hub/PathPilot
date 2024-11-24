package kdg.be.pathpilot.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/obstacle")
    public String index() {
        return "obstacles";
    }
}
