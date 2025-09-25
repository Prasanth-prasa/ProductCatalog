package edu.guvi.ThymeleafAssignment.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.guvi.ThymeleafAssignment.model.Product;

public interface ProductRepository extends JpaRepository<Product,Long>{

    
    List<Product> findByCategory(String category);

}  

