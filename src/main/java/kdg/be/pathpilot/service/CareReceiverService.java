package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.CareReceiver;
import kdg.be.pathpilot.domain.CareGiver;

import java.util.List;

public interface CareReceiverService {
    List<CareReceiver> getReceiversForCaregiver(CareGiver caregiver);
    CareReceiver saveReceiver(CareReceiver receiver);
    CareReceiver findById(int id);
}
