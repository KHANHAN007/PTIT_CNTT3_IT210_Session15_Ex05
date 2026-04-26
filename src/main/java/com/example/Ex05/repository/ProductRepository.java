package com.example.Ex05.repository;

import com.example.Ex05.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryAndStatus(String category, String status);

    @Modifying
    @Query("""
        UPDATE Product p
        SET p.price = p.price - (p.price * :discount / 100)
        WHERE p.category = :category
        AND p.status = 'ACTIVE'
    """)
    int bulkDiscount(@Param("category") String category,
                     @Param("discount") double discount);
}