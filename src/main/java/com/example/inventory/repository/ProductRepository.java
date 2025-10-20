package com.example.inventory.repository;

import com.example.inventory.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);
    List<Product> findByNameContaining(String keyword);

    @Query("SELECT p FROM Product p WHERE p.name LIKE %:pattern%")
    List<Product> searchByNamePattern(@Param("pattern") String pattern);

    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :min AND :max")
    List<Product> findProductsInPriceRange(@Param("min") double min, @Param("max") double max);

    @Modifying
    @Transactional
    @Query("DELETE FROM Product p WHERE p.price < :price")
    void deleteLowPriced(@Param("price") double price);
}
