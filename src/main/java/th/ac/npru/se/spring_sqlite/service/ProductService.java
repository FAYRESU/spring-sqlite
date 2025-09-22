// src/main/java/th/ac/npru/se/spring_sqlite/service/ProductService.java
package th.ac.npru.se.spring_sqlite.service;

import th.ac.npru.se.spring_sqlite.model.Product;
import th.ac.npru.se.spring_sqlite.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // ระบุว่าเป็น Service Component
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Integer id) {
        return productRepository.findById(id);
    }

    public void createProduct(Product product) {
        productRepository.save(product);
    }

    public boolean updateProduct(Integer id, Product product) {
        if (productRepository.findById(id).isPresent()) {
            productRepository.update(id, product);
            return true;
        }
        return false;
    }

    public boolean deleteProduct(Integer id) {
        if (productRepository.findById(id).isPresent()) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
}