package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.domain.CareReceiver;
import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.domain.SmartStick;
import kdg.be.pathpilot.dto.CareReceiverDto;
import kdg.be.pathpilot.repository.SmartStickRepository;
import kdg.be.pathpilot.service.CareReceiverService;
import kdg.be.pathpilot.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/caregiver")
public class CareReceiverController {

    private final CareReceiverService receiverService;
    private final SmartStickRepository smartStickRepository;
    private final UserService userService;

    public CareReceiverController(CareReceiverService receiverService, SmartStickRepository smartStickRepository, UserService userService) {
        this.receiverService = receiverService;
        this.smartStickRepository = smartStickRepository;
        this.userService = userService;
    }

    @GetMapping("/receivers/add")
    public String showAddReceiverForm(Model model) {
        model.addAttribute("receiver", new CareReceiverDto());
//        model.addAttribute("smartSticks", smartStickRepository.findAll());
        List<SmartStick> unassignedSticks = smartStickRepository.findByCareReceiverIsNull();
        model.addAttribute("smartSticks", unassignedSticks);
        return "add-receiver";
    }


    @PostMapping("/receivers/add")
    public String saveReceiver(@ModelAttribute("receiver") CareReceiverDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CareGiver caregiver = (CareGiver) userService.findByUsername(auth.getName());

        SmartStick stick = smartStickRepository.findById(dto.getSmartStickId())
                .orElseThrow(() -> new RuntimeException("Stick not found"));

        CareReceiver receiver = new CareReceiver();
        receiver.setName(dto.getName());
        receiver.setUsername(dto.getUsername());
        receiver.setEmail(dto.getEmail());
        receiver.setPhone(dto.getPhone());
        receiver.setAddress(dto.getAddress());
        receiver.setPassword("N/A");
        receiver.setCaregiver(caregiver);
        receiver.setSmartStick(stick);

        receiverService.saveReceiver(receiver);

        return "redirect:/caregiver";
    }


}
