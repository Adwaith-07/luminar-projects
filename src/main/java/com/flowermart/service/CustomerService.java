package com.flowermart.service;

import java.util.List;
import java.util.Optional;

import com.flowermart.entity.Customers;

public interface CustomerService {

	List<Customers> getAllCustomers();

	Optional<Customers> getCustomerById(Integer id);

	Customers saveCustomer(Customers customer);

	void deleteCustomer(Integer id);

}
