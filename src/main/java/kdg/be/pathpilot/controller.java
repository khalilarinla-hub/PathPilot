package kdg.be.pathpilot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class controller {



    private SensorService sensorService;

    public controller(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    @GetMapping()
    public String showData(Model model){
        // Get the latest distance from the serial reader service
        String latestDistance = sensorService.getLatestDistance();
        model.addAttribute("distance", latestDistance);
        return "dataView";  // This corresponds to the Thymeleaf template name
    }



}
