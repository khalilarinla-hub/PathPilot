package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/admin")
    public String getAdminDash(Model model){
        model.addAttribute("totalUsers", adminService.countUsers());
        model.addAttribute("totalGivers", adminService.countCaregivers());
        model.addAttribute("totalReceivers", adminService.countCareReceivers());
        return "admin_dash";
    }

}
