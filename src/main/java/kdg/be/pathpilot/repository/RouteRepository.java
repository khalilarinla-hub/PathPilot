package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.Route;
import kdg.be.pathpilot.domain.CareTaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RouteRepository extends JpaRepository<Route, Integer> {

//    // Find all routes for a specific CareTaker
//    List<Route> findByUser(CareTaker user);
//
//    // Optional: get routes ordered by startTime (latest first)
//    List<Route> findAllByOrderByStartTimeDesc();
//
//    // Optional: get routes for a user ordered by date
//    List<Route> findByUserOrderByStartTimeDesc(CareTaker user);
}
