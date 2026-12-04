package com.flowermart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flowermart.entity.StockDetails;

public interface StockDetailsRepository extends JpaRepository<StockDetails, Integer> {

}
