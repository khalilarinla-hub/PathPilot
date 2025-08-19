package kdg.be.pathpilot.service;

import jakarta.transaction.Transactional;
import kdg.be.pathpilot.domain.Admin;
import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.domain.CareReceiver;
import kdg.be.pathpilot.domain.User;
import kdg.be.pathpilot.exception.UserNotFoundException;
import kdg.be.pathpilot.repository.CareGiverRepository;
import kdg.be.pathpilot.repository.CareReceiverRepository;
import kdg.be.pathpilot.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional
public class AdminServiceImp implements AdminService{

    private final UserRepository userRepository;
    private final CareGiverRepository careGiverRepository;
    private final CareReceiverRepository careReceiverRepository;

    public AdminServiceImp(UserRepository userRepository, CareGiverRepository careGiverRepository, CareReceiverRepository careReceiverRepository) {
        this.userRepository = userRepository;
        this.careGiverRepository = careGiverRepository;
        this.careReceiverRepository = careReceiverRepository;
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

}
