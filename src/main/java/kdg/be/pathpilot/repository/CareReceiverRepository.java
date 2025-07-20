package kdg.be.pathpilot.repository;


import kdg.be.pathpilot.domain.CareGiver;
import kdg.be.pathpilot.domain.CareReceiver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CareReceiverRepository extends JpaRepository<CareReceiver, Integer> {

    List<CareReceiver> findByCaregiver(CareGiver caregiver);

}
