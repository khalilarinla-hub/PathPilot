package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.GpsData;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GpsLocationRepository extends JpaRepository<GpsData, Integer> {

    GpsData findFirstByOrderByIdDesc();
    List<GpsData> findAll();
    GpsData findFirstByOrderByIdAsc();

}
