package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.domain.LocationData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GpsLocationRepository extends JpaRepository<GpsData, Integer> {

    GpsData findFirstByOrderByIdDesc();
}
