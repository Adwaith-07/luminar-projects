package com.flowermart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flowermart.entity.Customers;

public interface CustomersRepository extends JpaRepository<Customers, Integer> {

}
