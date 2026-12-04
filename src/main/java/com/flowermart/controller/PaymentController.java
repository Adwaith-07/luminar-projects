package com.flowermart.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.flowermart.entity.Payment;
import com.flowermart.service.PaymentService;

@Controller
public class PaymentController {
	private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/payments")
    public String getAllPayments(Model model) {

        List<Payment> paymentList = paymentService.getAllPayments();

        model.addAttribute("paymentList", paymentList);

        return "payments";
    }
    @PostMapping("/add-payment")
    public String addPayment(@ModelAttribute Payment payment) {

        paymentService.savePayment(payment);

        return "redirect:/payments";
    }
}
