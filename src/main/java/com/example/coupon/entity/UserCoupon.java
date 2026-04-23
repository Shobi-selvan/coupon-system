package com.example.coupon.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UserCoupon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long couponId;
    private boolean isUsed;
}