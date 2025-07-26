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
import java.util.Optional;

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
        return "add-receiver";
    }


    @PostMapping("/receivers/add")
    public String saveReceiver(@ModelAttribute("receiver") CareReceiverDto dto, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CareGiver caregiver = (CareGiver) userService.findByUsername(auth.getName());

        Optional<SmartStick> optionalStick = smartStickRepository.findBySerialNumber(dto.getSmartStickSerial());

        if (optionalStick.isEmpty()) {
            model.addAttribute("error", "Smart stick not found.");
            return "add-receiver";
        }

        var stick = optionalStick.get();

        if (stick.getCareReceiver() != null) {
            model.addAttribute("error", "This Smart Stick is already assigned to another user.");
            return "add-receiver";
        }

        CareReceiver receiver = new CareReceiver();
        receiver.setName(dto.getName());
        receiver.setPhone(dto.getPhone());
        receiver.setAddress(dto.getAddress());
        receiver.setCaregiver(caregiver);
        receiver.setSmartStick(stick);

        receiverService.saveReceiver(receiver);

        return "redirect:/caregiver";
    }


}
