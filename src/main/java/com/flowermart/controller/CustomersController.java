package com.flowermart.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.flowermart.entity.Customers;
import com.flowermart.service.CustomerService;

@Controller
public class CustomersController {

    private final CustomerService customersService;

    public CustomersController(CustomerService customersService) {
        this.customersService = customersService;
    }

    @GetMapping("/customers")
    public String showCustomers(Model model) {

        List<Customers> customers = customersService.getAllCustomers();

        model.addAttribute("customers", customers);

        return "customers";
    }
    @PostMapping("/add-customer")
    public String addCustomer(@ModelAttribute Customers customer) {

        customersService.saveCustomer(customer);

        return "redirect:/customers";
    }
    @GetMapping("/edit-customer/{id}")
    public String editCustomer(@PathVariable Integer id, Model model) {

        Customers customer = customersService.getCustomerById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        model.addAttribute("customer", customer);

        return "edit-customer";
    }
    @PostMapping("/delete-customer/{id}")
    public String deleteCustomer(@PathVariable Integer id) {

        customersService.deleteCustomer(id);

        return "redirect:/customers";
    }
    @PostMapping("/update-customer")
    public String updateCustomer(@ModelAttribute Customers customer) {

        customersService.saveCustomer(customer);

        return "redirect:/customers";
    }
}