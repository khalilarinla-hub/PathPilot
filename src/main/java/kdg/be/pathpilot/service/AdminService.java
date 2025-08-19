package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.domain.CareReceiver;
import kdg.be.pathpilot.domain.SmartStick;
import kdg.be.pathpilot.domain.User;

import java.util.List;

public interface AdminService{

   User findUserByUsername(String username);
   User findById(int id);

    List<CareGiver> getAllCaregivers();
    List<CareReceiver> getAllCareReceivers();

    long countCaregivers();
    long countCareReceivers();
    long countUsers();
    long countSmartSticks();
    List<SmartStick> getAllSmartSticks();

    void deleteCareReceiver(int id);
    void deleteCaregiver(int id);
    void deleteSmartStick(int id);
}
