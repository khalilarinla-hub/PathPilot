package kdg.be.pathpilot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import kdg.be.pathpilot.repository.PurchaseRepository;
import kdg.be.pathpilot.models.Purchase;

@Service
public class ProductServiceImp implements ProductService {

    @Autowired
    private PurchaseRepository purchaseRepository;

    public Long assignProductToUser(Long productId, Long userId) {
        Purchase purchase = new Purchase();
        purchase.setProductId(productId);
        purchase.setUserId(userId);
        Purchase savedPurchase = purchaseRepository.save(purchase);
        return savedPurchase.getId();
    }
}