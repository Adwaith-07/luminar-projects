package com.flowermart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flowermart.entity.FlowerStockHistory;

public interface FlowerStockHistoryRepository extends JpaRepository<FlowerStockHistory, Integer> {

}
