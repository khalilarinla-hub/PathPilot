package kdg.be.pathpilot.repository;


import kdg.be.pathpilot.domain.CareReceiver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CareReceiverRepository extends JpaRepository<CareReceiver, Integer> {
//    List<CareTaker> findByCaregiver_Id(int caregiverId);
}
