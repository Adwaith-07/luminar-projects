package com.flowermart.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.flowermart.entity.SalesSubItemsDetails;
import com.flowermart.service.SalesSubItemsDetailsService;

@Controller
public class SalesSubItemsDetailsController {
	private final SalesSubItemsDetailsService salesSubItemsDetailsService;

    public SalesSubItemsDetailsController(
            SalesSubItemsDetailsService salesSubItemsDetailsService) {
        this.salesSubItemsDetailsService = salesSubItemsDetailsService;
    }

    @GetMapping("/sales-items")
    public String getAllSalesItems(Model model) {

        List<SalesSubItemsDetails> salesItems =
                salesSubItemsDetailsService.getAllSalesItems();

        model.addAttribute("salesItems", salesItems);

        return "sales-items";
    }
}
