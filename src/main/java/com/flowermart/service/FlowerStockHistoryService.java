package com.flowermart.service;

import java.util.List;
import java.util.Optional;

import com.flowermart.entity.FlowerStockHistory;

public interface FlowerStockHistoryService {

	List<FlowerStockHistory> getAllFlowerStockHistory();

	Optional<FlowerStockHistory> getFlowerStockHistoryById(Integer id);

	FlowerStockHistory saveFlowerStockHistory(FlowerStockHistory history);

	void deleteFlowerStockHistory(Integer id);

}
