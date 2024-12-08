package kdg.be.pathpilot.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Model model) {
        return "mainpage";
    }


    @GetMapping("/product")
    public String product() {
        return "product";
    }

    @GetMapping("/team")
    public String team() {
        return "team";
    }




}
