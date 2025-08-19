package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.GpsData;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface GpsLocationRepository extends JpaRepository<GpsData, Integer> {

    List<GpsData> findByTimeBetween(LocalDateTime start, LocalDateTime end);

    @Query("""
     SELECT g FROM GpsData g
    WHERE g.smartStick.id = (
        SELECT c.smartStick.id FROM CareReceiver c WHERE c.id = :receiverId
    )
""")
    List<GpsData> findByCareReceiverId(@Param("receiverId") int id);

    @Query("""
    SELECT g FROM GpsData g
    WHERE g.smartStick.id = (
        SELECT c.smartStick.id FROM CareReceiver c WHERE c.id = :receiverId
    )
    ORDER BY g.time DESC
    LIMIT 1
""")
    GpsData findLatestGpsByCareReceiverId(@Param("receiverId") int receiverId);


    Optional<GpsData> findFirstBySmartStickIdOrderByTimeDesc(int smartStickId);

}
