package kdg.be.pathpilot.service;

import jakarta.transaction.Transactional;
import kdg.be.pathpilot.domain.*;
import kdg.be.pathpilot.exception.UserNotFoundException;
import kdg.be.pathpilot.repository.CareGiverRepository;
import kdg.be.pathpilot.repository.CareReceiverRepository;
import kdg.be.pathpilot.repository.SmartStickRepository;
import kdg.be.pathpilot.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional
public class AdminServiceImp implements AdminService{

    private final UserRepository userRepository;
    private final CareGiverRepository careGiverRepository;
    private final CareReceiverRepository careReceiverRepository;

    private final SmartStickRepository smartStickRepository;

    public AdminServiceImp(UserRepository userRepository, CareGiverRepository careGiverRepository, CareReceiverRepository careReceiverRepository, SmartStickRepository smartStickRepository) {
        this.userRepository = userRepository;
        this.careGiverRepository = careGiverRepository;
        this.careReceiverRepository = careReceiverRepository;
        this.smartStickRepository = smartStickRepository;
    }



    @Override
    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User findById(int id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User Not Found!"));
    }

    @Override
    public List<CareGiver> getAllCaregivers() {
        return careGiverRepository.findAll();
    }

    @Override
    public List<CareReceiver> getAllCareReceivers() {
        return careReceiverRepository.findAll();
    }

    @Override
    public long countCaregivers() {
        return careGiverRepository.count();
    }

    @Override
    public long countCareReceivers() {
        return careReceiverRepository.count();
    }

    @Override
    public long countUsers(){
        return userRepository.count();
    }

    @Override
    public long countSmartSticks() {
        return smartStickRepository.count();
    }

    @Override
    public List<SmartStick> getAllSmartSticks() {
        return smartStickRepository.findAll();
    }

    @Override
    public void deleteCareReceiver(int id) {
        careReceiverRepository.deleteById(id);
    }

    @Override
    public void deleteCaregiver(int id) {
        careGiverRepository.deleteById(id);
    }

    @Override
    public void deleteSmartStick(int id) {
        smartStickRepository.deleteById(id);
    }

}
