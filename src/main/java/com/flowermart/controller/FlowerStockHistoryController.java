package com.flowermart.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.flowermart.entity.FlowerStockHistory;
import com.flowermart.service.FlowerStockHistoryService;

@Controller
public class FlowerStockHistoryController {
private final FlowerStockHistoryService flowerStockHistoryService;

public FlowerStockHistoryController(FlowerStockHistoryService flowerStockHistoryService) {
	
	this.flowerStockHistoryService = flowerStockHistoryService;
	
}
@GetMapping("/flower-stock-history")
public String getAllFlowerStockHistory(Model model) {

    List<FlowerStockHistory> historyList =
            flowerStockHistoryService.getAllFlowerStockHistory();

    model.addAttribute("historyList", historyList);

    return "flower-stock-history";
}
@PostMapping("/add-flower-stock-history")
public String addHistory(@ModelAttribute FlowerStockHistory history) {
    flowerStockHistoryService.saveFlowerStockHistory(history);
    return "redirect:/flower-stock-history";
}
}
