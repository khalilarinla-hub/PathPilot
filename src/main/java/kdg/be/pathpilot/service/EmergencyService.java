package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.EmergencyEvent;

import java.util.List;

public interface EmergencyService {
    EmergencyEvent createEmergency(int smartStickId, int gpsDataId);
    void resolveEmergency(int emergencyId);
    List<EmergencyEvent> getActiveEmergenciesForCaregiver(int caregiverId);
    EmergencyEvent createEmergencyFromLatestGps(int smartStickId);


}
