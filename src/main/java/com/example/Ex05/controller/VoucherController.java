package com.example.Ex05.controller;

import com.example.Ex05.exception.VoucherException;
import com.example.Ex05.service.VoucherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/voucher")
public class VoucherController {
    private final VoucherService service;

    public VoucherController(VoucherService service) {
        this.service = service;
    }

    @PostMapping("/apply")
    public String apply(@RequestParam String code, Model model) {
        Long userId = 1L;
        try {
            String result = service.applyVoucher(userId, code);
            model.addAttribute("message", result);
        } catch (VoucherException e) {
            model.addAttribute("error", e.getMessage());
        } catch (Exception e) {
            model.addAttribute("error", "Có lỗi xảy ra, vui lòng thử lại");
        }
        return "cart";
    }
}