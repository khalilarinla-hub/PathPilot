package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RouteRepository extends JpaRepository<Route, Integer> {

    List<Route> findByUser_Id(int userId);


}
