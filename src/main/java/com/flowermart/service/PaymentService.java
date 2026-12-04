package com.flowermart.service;

import java.util.List;
import java.util.Optional;

import com.flowermart.entity.Payment;

public interface PaymentService {

	List<Payment> getAllPayments();

	Optional<Payment> getPaymentById(Integer id);

	Payment savePayment(Payment payment);

	void deletePayment(Integer id);

}
