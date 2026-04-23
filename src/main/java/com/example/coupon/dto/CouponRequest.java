package com.example.coupon.dto;

import lombok.Data;

@Data
public class CouponRequest {
    private Long userId;
    private String couponCode;
    private int amount;
}