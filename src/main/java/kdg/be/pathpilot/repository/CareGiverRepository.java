package kdg.be.pathpilot.repository;

import kdg.be.pathpilot.domain.CareGiver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CareGiverRepository extends JpaRepository<CareGiver, Integer> {
    CareGiver findByUsername(String username);
}
