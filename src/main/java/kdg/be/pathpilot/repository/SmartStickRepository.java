package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.domain.SmartStick;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SmartStickRepository extends JpaRepository<SmartStick, Integer> {

    List<SmartStick> findAll();
    List<SmartStick> findByCareReceiverIsNull();

}
