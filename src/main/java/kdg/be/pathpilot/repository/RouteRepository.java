package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RouteRepository extends JpaRepository<Route, Integer> {
    @Query("""
    SELECT r FROM Route r
    WHERE r.smartStick.id = (
        SELECT c.smartStick.id FROM CareReceiver c WHERE c.id = :receiverId
    )
""")
    List<Route> findByCareReceiverId(@Param("receiverId") int userId);

    //List<GpsData> findByCareReceiverIdOrdered(@Param("receiverId") int receiverId);

    @Query("SELECT r FROM Route r WHERE r.smartStick.id = :stickId AND r.endTime IS NULL")
    Route findActiveRouteByStick(@Param("stickId") int stickId);
}
