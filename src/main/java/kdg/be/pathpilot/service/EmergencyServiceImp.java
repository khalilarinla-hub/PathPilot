package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.CareReceiver;
import kdg.be.pathpilot.domain.EmergencyEvent;
import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.domain.SmartStick;
import kdg.be.pathpilot.dto.EmergencyEventDto;
import kdg.be.pathpilot.repository.EmergencyEventRepository;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import kdg.be.pathpilot.repository.SmartStickRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class EmergencyServiceImp implements EmergencyService{

    private final EmergencyEventRepository emergencyEventRepository;
    private final SmartStickRepository smartStickRepository;
    private final GpsLocationRepository gpsDataRepository;

    private final SimpMessagingTemplate messagingTemplate; // for WebSocket alerts

    public EmergencyServiceImp(
            EmergencyEventRepository emergencyEventRepository,
            SmartStickRepository smartStickRepository,
            GpsLocationRepository gpsDataRepository,
            SimpMessagingTemplate messagingTemplate) {
        this.emergencyEventRepository = emergencyEventRepository;
        this.smartStickRepository = smartStickRepository;
        this.gpsDataRepository = gpsDataRepository;
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public SmartStick getStickBySerialNum(String serialNumber){
        SmartStick stick = smartStickRepository.findBySerialNumber(serialNumber)
        .orElseThrow(() -> new IllegalArgumentException("SmartStick not found: " + serialNumber));
        return stick;
    }

    @Transactional
    @Override
    public EmergencyEvent createEmergencyFromLatestGps(int smartStickId) {
        SmartStick stick = smartStickRepository.findById(smartStickId)
                .orElseThrow(() -> new IllegalArgumentException("SmartStick not found: " + smartStickId));

        CareReceiver receiver = stick.getCareReceiver();

        // Get the latest GPS data for this smart stick
        GpsData latestGpsData = gpsDataRepository.findFirstBySmartStickIdOrderByTimeDesc(smartStickId)
                .orElseThrow(() -> new IllegalArgumentException("No GPS data found for smart stick: " + smartStickId));

        // Check if an active emergency already exists for this smart stick
        List<EmergencyEvent> existingActiveEmergencies = emergencyEventRepository
                .findBySmartStickIdAndActiveTrue(smartStickId);

        if (!existingActiveEmergencies.isEmpty()) {
            // Emergency already exists, return the existing one
            EmergencyEvent existing = existingActiveEmergencies.get(0);

            // Still send notification even if emergency exists (frontend might have missed it)
            if (receiver.getCaregiver() != null) {
                EmergencyEventDto emergencyDto = new EmergencyEventDto(existing);
                System.out.println("Sending existing emergency notification to caregiver ID: " + receiver.getCaregiver().getId());
                messagingTemplate.convertAndSendToUser(
                        String.valueOf(receiver.getCaregiver().getId()),
                        "/queue/emergencies",  // This will become /user/{id}/queue/emergencies
                        emergencyDto
                );
            }
            return existing;
        }

        EmergencyEvent event = new EmergencyEvent();
        event.setTime(LocalDateTime.now());
        event.setSmartStick(stick);
        event.setCareReceiver(receiver);
        event.setGpsData(latestGpsData);
        event.setActive(true);

        EmergencyEvent saved = emergencyEventRepository.save(event);
        System.out.println("Created new emergency event: " + saved.getId());

        // Notify caregiver
        if (receiver.getCaregiver() != null) {
            EmergencyEventDto emergencyDto = new EmergencyEventDto(saved);
            System.out.println("Sending new emergency notification to caregiver ID: " + receiver.getCaregiver().getId());
            messagingTemplate.convertAndSendToUser(
                    String.valueOf(receiver.getCaregiver().getId()),
                    "/queue/emergencies",
                    emergencyDto
            );

            // Also send to general topic for debugging
            messagingTemplate.convertAndSend("/topic/emergency", emergencyDto);
        }

        return saved;
    }







     // Handle a new emergency triggered by a stick
    @Transactional
    @Override
    public EmergencyEvent createEmergency(int smartStickId, int gpsDataId) {
        SmartStick stick = smartStickRepository.findById(smartStickId)
                .orElseThrow(() -> new IllegalArgumentException("SmartStick not found: " + smartStickId));

        CareReceiver receiver = stick.getCareReceiver();
        GpsData gpsData = gpsDataRepository.findById(gpsDataId)
                .orElseThrow(() -> new IllegalArgumentException("GpsData not found: " + gpsDataId));

        EmergencyEvent event = new EmergencyEvent();
        event.setTime(LocalDateTime.now());
        event.setSmartStick(stick);
        event.setCareReceiver(receiver);
        event.setGpsData(gpsData);
        event.setActive(true);

        EmergencyEvent saved = emergencyEventRepository.save(event);

        // Notify caregiver (via WebSocket topic: /topic/caregiver/{id})
        if (receiver.getCaregiver() != null) {
            messagingTemplate.convertAndSend(
                    "/topic/caregiver/" + receiver.getCaregiver().getId(),
                    saved
            );
        }

        return saved;
    }


    // Mark an emergency as resolved (caregiver acknowledged)
    @Transactional
    @Override
    public void resolveEmergency(int emergencyId) {
        EmergencyEvent event = emergencyEventRepository.findById(emergencyId)
                .orElseThrow(() -> new IllegalArgumentException("Emergency not found: " + emergencyId));
        event.setActive(false);
        emergencyEventRepository.save(event);
    }

    // Get active emergencies for a caregiver
    @Override
    public List<EmergencyEvent> getActiveEmergenciesForCaregiver(int caregiverId) {
        return emergencyEventRepository.findByActiveTrue().stream()
                .filter(event -> event.getCareReceiver().getCaregiver() != null &&
                        event.getCareReceiver().getCaregiver().getId() == caregiverId)
                .toList();
    }

    @Override
    public List<EmergencyEvent> getAllEmergenciesForCareReceiver(int careReceiverId){
        return emergencyEventRepository.findAll().stream()
                .filter(e -> e.getCareReceiver().getId() == careReceiverId &&
                        e.getCareReceiver().getCaregiver() != null).toList();
    };


}
