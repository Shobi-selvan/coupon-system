package com.example.coupon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.coupon.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}