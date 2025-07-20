package kdg.be.pathpilot.repository;


import kdg.be.pathpilot.domain.CareTaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CareTakerRepository extends JpaRepository<CareTaker, Integer> {
//    List<CareTaker> findByCaregiver_Id(int caregiverId);
}
