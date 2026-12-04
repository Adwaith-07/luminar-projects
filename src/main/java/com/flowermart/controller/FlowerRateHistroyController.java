package com.flowermart.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.flowermart.entity.FlowerRateHistory;
import com.flowermart.service.FlowerRateHistoryService;

@Controller
public class FlowerRateHistroyController {
 private final FlowerRateHistoryService flowerRateHistoryService;

public FlowerRateHistroyController(FlowerRateHistoryService flowerRateHistoryService) {
	
	this.flowerRateHistoryService = flowerRateHistoryService;
}

@GetMapping("/flower-rate-history")
public String getAllFlowerRateHistory(Model model) {
	List<FlowerRateHistory>historyList=flowerRateHistoryService.getAllFlowerRateHistory();
	model.addAttribute("historyList", historyList);
	return "flower-rate-history";
}
@PostMapping("/add-flower-rate")
public String addFlowerRate(@ModelAttribute FlowerRateHistory history) {

    flowerRateHistoryService.saveFlowerRateHistory(history);

    return "redirect:/flower-rate-history";
}
}
