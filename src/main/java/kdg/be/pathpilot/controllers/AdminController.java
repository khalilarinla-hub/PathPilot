package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.util.Map;

@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/admin")
    public String getAdminDash(Model model, Principal principal) {
        model.addAttribute("totalUsers", adminService.countUsers());
        model.addAttribute("totalGivers", adminService.countCaregivers());
        model.addAttribute("totalReceivers", adminService.countCareReceivers());
        model.addAttribute("totalSmartSticks", adminService.countSmartSticks());
        model.addAttribute("loggedUser", principal.getName());
        return "admin_dash";
    }

    @GetMapping("/admin/dashboard/technicians")
    public String viewCaregivers(Model model) {
        model.addAttribute("caregivers", adminService.getAllCaregivers());
        return "caregivers";
    }

    @GetMapping("/admin/dashboard/results")
    public String viewCareReceivers(Model model) {
        model.addAttribute("careReceivers", adminService.getAllCareReceivers());
        return "care_receivers";
    }

    @GetMapping("/admin/dashboard/smartsticks")
    public String viewSmartSticks(Model model) {
        model.addAttribute("smartSticks", adminService.getAllSmartSticks());
        return "smart_sticks";
    }

    @PostMapping("/admin/dashboard/results/delete/{id}")
    public String deleteCareReceiver(@PathVariable int id) {
        adminService.deleteCareReceiver(id);
        return "redirect:/admin/dashboard/results";
    }

    @PostMapping("/admin/dashboard/technicians/delete/{id}")
    public String deleteCaregiver(@PathVariable int id) {
        adminService.deleteCaregiver(id);
        return "redirect:/admin/dashboard/technicians";
    }

    @PostMapping("/admin/dashboard/smartsticks/delete/{id}")
    public String deleteSmartStick(@PathVariable int id) {
        adminService.deleteSmartStick(id);
        return "redirect:/admin/dashboard/smartsticks";
    }


}