package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.domain.EmergencyEvent;
import kdg.be.pathpilot.service.CustomUserDetails;
import kdg.be.pathpilot.service.EmergencyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmergencyController {

    private final EmergencyService emergencyService;

    public EmergencyController(EmergencyService emergencyService) {
        this.emergencyService = emergencyService;
    }

    @PostMapping("/api/emergencies/{emergencyId}/resolve")
    public ResponseEntity<String> resolveEmergency(@PathVariable int emergencyId) {
        try {
            emergencyService.resolveEmergency(emergencyId);
            return ResponseEntity.ok("Emergency resolved");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Emergency not found");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to resolve emergency");
        }
    }

    @GetMapping("/api/emergencies/active")
    public ResponseEntity<List<EmergencyEvent>> getActiveEmergencies(Authentication authentication) {
        try {
            // Extract caregiver ID from authentication
            int caregiverId = getCaregiverIdFromAuthentication(authentication);
            List<EmergencyEvent> emergencies = emergencyService.getActiveEmergenciesForCaregiver(caregiverId);
            return ResponseEntity.ok(emergencies);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    private int getCaregiverIdFromAuthentication(Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetails) {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            return userDetails.getId();
        }
        throw new IllegalStateException("Unable to extract caregiver ID from authentication");
    }

}
