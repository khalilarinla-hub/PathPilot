package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.Obstacle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObstacleRepository extends JpaRepository<Obstacle, Integer> {

    Obstacle findFirstByOrderByIdDesc();


}
