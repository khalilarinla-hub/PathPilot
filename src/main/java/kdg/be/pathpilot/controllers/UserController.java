package kdg.be.pathpilot.controllers;


import jakarta.validation.Valid;
import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.domain.User;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import kdg.be.pathpilot.dto.UserDto;
import kdg.be.pathpilot.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login(Model model, UserDto userDto) {

        model.addAttribute("user", userDto);
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new UserDto());
        return "register";
    }

    @PostMapping("/register")
    public String registerSave(@Valid @ModelAttribute("user") UserDto userDto,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            return "register";
        }

        User user = userService.findByUsername(userDto.getUsername());
        if (user != null) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }

        userService.save(userDto);
        return "redirect:/register?success";
    }

    @GetMapping("/tutorial")
    public String tutorial() {
        return "frequent-routes"; // Returns the frequent-routes.html page
    }

}
