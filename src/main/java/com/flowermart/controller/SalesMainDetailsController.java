package com.flowermart.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.flowermart.entity.SalesMainDetails;
import com.flowermart.service.SalesMainDetailsService;

@Controller
public class SalesMainDetailsController {
	private final SalesMainDetailsService saleMainDetailsService;

    public SalesMainDetailsController(SalesMainDetailsService saleMainDetailsService) {
        this.saleMainDetailsService = saleMainDetailsService;
    }

    @GetMapping("/sales")
    public String getAllSales(Model model) {

        List<SalesMainDetails> salesList = saleMainDetailsService.getAllSales();

        model.addAttribute("salesList", salesList);

        return "sales";
    }
    @PostMapping("/add-sale")
    public String addSale(@ModelAttribute SalesMainDetails sale) {

        saleMainDetailsService.saveSale(sale);

        return "redirect:/sales";
    }
}
