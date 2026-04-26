package com.example.Ex05.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }
}