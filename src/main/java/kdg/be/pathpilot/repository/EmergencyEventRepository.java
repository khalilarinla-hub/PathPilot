package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.EmergencyEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmergencyEventRepository extends JpaRepository<EmergencyEvent, Integer> {
    List<EmergencyEvent> findByActiveTrue();
    List<EmergencyEvent> findBySmartStickIdAndActiveTrue(int smartStickId);

}
