package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.GpsLocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GpsLocationRepository extends JpaRepository<GpsLocation,Long> {
}
