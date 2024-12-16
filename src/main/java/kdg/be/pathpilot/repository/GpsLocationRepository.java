package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.GpsData;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface GpsLocationRepository extends JpaRepository<GpsData, Integer> {

    GpsData findFirstByOrderByIdDesc();
    List<GpsData> findAll();
    List<GpsData> findByTimeBetween(LocalDateTime start, LocalDateTime end);
    GpsData findFirstByOrderByIdAsc();

//    @Query("SELECT g FROM GpsData g WHERE DATE(g.time) = :selectedDate ORDER BY g.time")
//    List<GpsData> findByDate(@Param("selectedDate") LocalDate selectedDate);

}
