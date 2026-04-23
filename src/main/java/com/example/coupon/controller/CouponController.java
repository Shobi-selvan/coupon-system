package com.example.coupon.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import com.example.coupon.service.CouponService;
import com.example.coupon.dto.CouponRequest;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService service;

    @PostMapping("/validate-coupon")
    public String validate(@RequestBody CouponRequest req) {
        return service.validateCoupon(req.getUserId(), req.getCouponCode(), req.getAmount());
    }

    @PostMapping("/apply-coupon")
    public String apply(@RequestBody CouponRequest req) {
        return service.applyCoupon(req.getUserId(), req.getCouponCode(), req.getAmount());
    }
}