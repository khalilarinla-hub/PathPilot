package kdg.be.pathpilot.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import kdg.be.pathpilot.services.ProductService;

@Controller
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/buy")
    public String showBuyProductForm() {
        return "buyProduct";
    }

    @PostMapping("/buy")
    public String buyProduct(Model model) {
        Long generatedProductId = productService.assignProductToUser(1L, 1L); // Example productId and userId
        model.addAttribute("generatedProductId", generatedProductId);
        return "productPurchased";
    }
}