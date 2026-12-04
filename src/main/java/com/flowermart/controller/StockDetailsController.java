package com.flowermart.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.flowermart.entity.StockDetails;
import com.flowermart.service.StockDetailsService;
@Controller
public class StockDetailsController {

	
	private final StockDetailsService stockDetailsService;
	
	public StockDetailsController(StockDetailsService stockDetailsService) {
		
		this.stockDetailsService = stockDetailsService;
	}
	
	@GetMapping("/stock")
    public String showStock(Model model) {

        List<StockDetails> stockList = stockDetailsService.getAllStockDetails();

        model.addAttribute("stockList", stockList);

        return "stock";
    }
	@PostMapping("/add-stock")
	public String addStock(@ModelAttribute StockDetails stockDetails) {
		stockDetailsService.saveStockDetails(stockDetails);
		return "redirect:/stock";
	}
	@PostMapping("/delete-stock/{id}")
	public String deleteStock(@PathVariable Integer id) {

	    stockDetailsService.deleteStockDetails(id);

	    return "redirect:/stock";
	}
	@GetMapping("/edit-stock/{id}")
	public String editStock(@PathVariable Integer id, Model model) {

	    StockDetails stock = stockDetailsService.getStockDetailsById(id)
	            .orElseThrow(() -> new RuntimeException("Stock not found"));

	    model.addAttribute("stock", stock);

	    return "edit-stock";
	}
	@PostMapping("/update-stock")
	public String updateStock(@ModelAttribute StockDetails stockDetails) {

	    stockDetailsService.saveStockDetails(stockDetails);

	    return "redirect:/stock";
	}
}
