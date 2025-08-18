package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.domain.CareReceiver;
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
}
