package com.example.coupon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.example.coupon.entity.UserCoupon;

public interface UserCouponRepository extends JpaRepository<UserCoupon, Long> {
    Optional<UserCoupon> findByUserIdAndCouponId(Long userId, Long couponId);
}