package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.Obstacle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ObstacleRepository extends JpaRepository<Obstacle, Integer> {

    Obstacle findFirstByOrderByIdDesc();
    List<Obstacle> findAll();
    List<Obstacle> findByUser_Id(Integer userId);
//    List<Obstacle> findByCareReceiverId(int receiverId);



}
