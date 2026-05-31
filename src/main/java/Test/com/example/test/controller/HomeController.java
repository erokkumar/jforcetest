package Test.com.example.test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import Test.com.example.test.model.Product;
import Test.com.example.test.service.ProductService;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    private final ProductService productService;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String search,
                       @RequestParam(required = false) String category,
                       Model model,
                       HttpSession session) {

        if (search != null && !search.isBlank()) {
            model.addAttribute("products", productService.search(search));
        } else if (category != null && !category.isBlank()) {
            model.addAttribute("products", productService.findByCategory(category));
        } else {
            model.addAttribute("products", productService.findAll());
        }

        model.addAttribute("saleProducts", productService.findOnSale());
        model.addAttribute("search", search);
        model.addAttribute("activeCategory", category);
        model.addAttribute("username", session.getAttribute("username"));
        return "index";
    }

    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable Long id, Model model, HttpSession session) {
        Product product = productService.findById(id);
        if (product == null) {
            return "redirect:/";
        }
        model.addAttribute("product", product);
        model.addAttribute("username", session.getAttribute("username"));
        return "product";
    }
}
