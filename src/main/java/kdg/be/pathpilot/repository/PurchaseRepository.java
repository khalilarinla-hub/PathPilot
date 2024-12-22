package kdg.be.pathpilot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import kdg.be.pathpilot.models.Purchase;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
}