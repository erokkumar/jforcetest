package Test.com.example.test.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Test.com.example.test.model.Product;
import Test.com.example.test.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public List<Product> findOnSale() {
        return productRepository.findByOnSaleTrue();
    }

    public List<Product> findByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    public List<Product> search(String query) {
        return productRepository
                .findByNameContainingIgnoreCaseOrShortDescriptionContainingIgnoreCase(query, query);
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElse(null);
    }
}
