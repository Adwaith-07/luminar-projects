package com.flowermart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.flowermart.repository.CustomersRepository;
import com.flowermart.repository.FlowerRepository;
import com.flowermart.repository.SalesMainDetailsRepository;
import com.flowermart.repository.StockDetailsRepository;

@Controller
public class DashBoardController {

    private final FlowerRepository flowerRepository;
    private final CustomersRepository customersRepository;
    private final StockDetailsRepository stockDetailsRepository;
    private final SalesMainDetailsRepository salesMainDetailsRepository;
    public DashBoardController(FlowerRepository flowerRepository,CustomersRepository customersRepository,StockDetailsRepository stockDetailsRepository,
     SalesMainDetailsRepository salesMainDetailsRepository) {
        this.flowerRepository = flowerRepository;
        this.customersRepository=customersRepository;
        this.stockDetailsRepository=stockDetailsRepository;
        this.salesMainDetailsRepository=salesMainDetailsRepository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
    	long totalCustomers=customersRepository.count();
        long totalFlowers = flowerRepository.count();
        long totalStockRecords=stockDetailsRepository.count();
        long totalSales=salesMainDetailsRepository.count();
        model.addAttribute("totalFlowers", totalFlowers);
        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("totalStockRecords", totalStockRecords);
        model.addAttribute("totalSales", totalSales);

        return "dashboard";
    }
}