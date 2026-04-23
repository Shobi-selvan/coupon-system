package com.example.coupon.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import com.example.coupon.entity.*;
import com.example.coupon.repository.*;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepo;
    private final UserCouponRepository userCouponRepo;
    private final TransactionRepository transactionRepo;

    public String validateCoupon(Long userId, String code, int amount) {

        Coupon coupon = couponRepo.findByCode(code).orElse(null);

        if (coupon == null || !coupon.isActive())
            return "Invalid";

        UserCoupon uc = userCouponRepo
                .findByUserIdAndCouponId(userId, coupon.getId())
                .orElse(null);

        if (uc != null && uc.isUsed())
            return "Already Used";

        return "Valid | Final Amount: 0";
    }

    @Transactional
    public String applyCoupon(Long userId, String code, int amount) {

        Coupon coupon = couponRepo.findByCode(code).orElse(null);

        if (coupon == null || !coupon.isActive())
            return "Invalid";

        UserCoupon uc = userCouponRepo
                .findByUserIdAndCouponId(userId, coupon.getId())
                .orElse(null);

        if (uc != null && uc.isUsed())
            return "Already Used";

        if (uc == null) {
            uc = new UserCoupon();
            uc.setUserId(userId);
            uc.setCouponId(coupon.getId());
            uc.setUsed(false);
            userCouponRepo.save(uc);
        }

        Transaction tx = new Transaction();
        tx.setUserId(userId);
        tx.setAmount(amount);
        tx.setDiscount(amount);
        tx.setFinalAmount(0);
        transactionRepo.save(tx);

        uc.setUsed(true);
        userCouponRepo.save(uc);

        return "Success";
    }
}