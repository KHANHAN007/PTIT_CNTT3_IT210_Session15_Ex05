package com.example.Ex05.controller;

import com.example.Ex05.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/discount-page")
    public String discountPage() {
        return "discount";
    }

    @PostMapping("/discount")
    public String discount(@RequestParam String category, @RequestParam double discount, Model model) {

        String result = service.applyDiscount(category, discount);
        model.addAttribute("message", result);
        return "discount";
    }
}