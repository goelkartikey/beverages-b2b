package com.kunaltrading.beverages.repository;

import com.kunaltrading.beverages.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Spring Data JPA auto-implements this just from the method name!
    List<Product> findByCategory(Product.Category category);

    // Search by name containing a keyword (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // For low stock alert on dashboard
   List<Product> findByStockQuantityLessThan(int threshold);
}