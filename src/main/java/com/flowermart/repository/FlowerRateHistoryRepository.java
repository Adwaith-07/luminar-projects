package com.flowermart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flowermart.entity.FlowerRateHistory;

public interface FlowerRateHistoryRepository extends JpaRepository<FlowerRateHistory, Integer>{

}
