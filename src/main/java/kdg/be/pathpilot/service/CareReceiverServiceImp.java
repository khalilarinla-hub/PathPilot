package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.CareReceiver;
import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.repository.CareReceiverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CareReceiverServiceImp implements CareReceiverService {

    private final CareReceiverRepository receiverRepository;

    public CareReceiverServiceImp(CareReceiverRepository receiverRepository) {
        this.receiverRepository = receiverRepository;
    }

    @Override
    public List<CareReceiver> getReceiversForCaregiver(CareGiver caregiver) {
        return receiverRepository.findByCaregiver(caregiver);
    }

    @Override
    public CareReceiver saveReceiver(CareReceiver receiver) {
        return receiverRepository.save(receiver);
    }

    @Override
    public CareReceiver findById(int id){
        return receiverRepository.findById(id).orElse(null);
    }
}
