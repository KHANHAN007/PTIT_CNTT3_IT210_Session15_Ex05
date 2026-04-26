package com.example.Ex05.service;

import com.example.Ex05.entity.Product;
import com.example.Ex05.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public String applyDiscount(String category, double discount) {
        if (discount <= 0 || discount > 100) {
            return "Phần trăm giảm giá không hợp lệ (0 < discount ≤ 100)";
        }
        List<Product> products = repo.findByCategoryAndStatus(category, "ACTIVE");
        if (products.isEmpty()) {
            return "Không tìm thấy sản phẩm nào để cập nhật";
        }
        int updated = repo.bulkDiscount(category, discount);
        return "Đã cập nhật " + updated + " sản phẩm";
    }
}