package edu.guvi.ThymeleafAssignment.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.guvi.ThymeleafAssignment.Repository.ProductRepository;
import edu.guvi.ThymeleafAssignment.model.Product;

@Service
public class ProductService {
    
    @Autowired
    ProductRepository productRepository;

     public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }


}
