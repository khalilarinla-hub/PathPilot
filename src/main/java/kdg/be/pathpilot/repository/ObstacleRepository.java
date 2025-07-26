package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.Obstacle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ObstacleRepository extends JpaRepository<Obstacle, Integer> {
    Obstacle findFirstByOrderByIdDesc();

    // Find all obstacles by care receiver id (through smart stick)
    @Query("SELECT o FROM Obstacle o JOIN o.smartStick s JOIN s.careReceiver c WHERE c.id = :receiverId")
    List<Obstacle> findByCareReceiverId(@Param("receiverId") int receiverId);

    // Find obstacles for a specific care receiver on a specific date
    @Query("SELECT o FROM Obstacle o JOIN o.smartStick s JOIN s.careReceiver c WHERE c.id = :receiverId AND FUNCTION('DATE', o.time) = :date")
    List<Obstacle> findByCareReceiverIdAndDate(@Param("receiverId") int receiverId, @Param("date") LocalDate date);

}
