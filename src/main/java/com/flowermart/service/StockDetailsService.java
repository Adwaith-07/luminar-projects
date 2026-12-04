package com.flowermart.service;

import java.util.List;
import java.util.Optional;

import com.flowermart.entity.StockDetails;

public interface StockDetailsService {

	Optional<StockDetails> getStockDetailsById(Integer id);

	StockDetails saveStockDetails(StockDetails stockDetails);

	void deleteStockDetails(Integer id);

	List<StockDetails> getAllStockDetails();

}
