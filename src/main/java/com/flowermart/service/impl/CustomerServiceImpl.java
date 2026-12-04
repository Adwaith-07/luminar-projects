package com.flowermart.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.flowermart.entity.Customers;
import com.flowermart.repository.CustomersRepository;
import com.flowermart.service.CustomerService;
@Service
public class CustomerServiceImpl implements CustomerService {
private final CustomersRepository customersRepository;
public CustomerServiceImpl(CustomersRepository customersRepository) {
	this.customersRepository=customersRepository;
}
@Override
public List<Customers> getAllCustomers() {
    return customersRepository.findAll();
}

@Override
public Optional<Customers> getCustomerById(Integer id) {
    return customersRepository.findById(id);
}

@Override
public Customers saveCustomer(Customers customer) {
    return customersRepository.save(customer);
}

@Override
public void deleteCustomer(Integer id) {
    customersRepository.deleteById(id);
}



 }
