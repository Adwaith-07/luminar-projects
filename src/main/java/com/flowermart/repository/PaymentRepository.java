package com.flowermart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flowermart.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

}
