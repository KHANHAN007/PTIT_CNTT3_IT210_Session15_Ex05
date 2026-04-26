package com.example.Ex05.service;

import com.example.Ex05.entity.*;
import com.example.Ex05.exception.VoucherException;
import com.example.Ex05.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VoucherService {
    private final VoucherRepository voucherRepo;
    private final UserVoucherRepository userVoucherRepo;

    public VoucherService(VoucherRepository voucherRepo,
                          UserVoucherRepository userVoucherRepo) {
        this.voucherRepo = voucherRepo;
        this.userVoucherRepo = userVoucherRepo;
    }

    @Transactional
    public String applyVoucher(Long userId, String code) {
        Voucher voucher = voucherRepo.findByCodeForUpdate(code)
                .orElseThrow(() -> new VoucherException("Voucher không tồn tại"));

        if (!voucher.getStatus().equals("ACTIVE")) {
            throw new VoucherException("Voucher không còn hiệu lực");
        }

        if (voucher.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new VoucherException("Voucher đã hết hạn");
        }

        if (userVoucherRepo.existsByUserIdAndVoucherId(userId, voucher.getId())) {
            throw new VoucherException("Bạn đã sử dụng voucher này");
        }

        if (voucher.getQuantity() <= 0) {
            throw new VoucherException("Voucher đã hết lượt sử dụng");
        }

        voucher.setQuantity(voucher.getQuantity() - 1);
        UserVoucher uv = new UserVoucher();
        uv.setUserId(userId);
        uv.setVoucherId(voucher.getId());
        userVoucherRepo.save(uv);
        return "Áp dụng voucher thành công!";
    }
}