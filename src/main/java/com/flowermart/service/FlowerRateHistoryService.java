package com.flowermart.service;

import java.util.List;
import java.util.Optional;

import com.flowermart.entity.FlowerRateHistory;


public interface FlowerRateHistoryService {

	List<FlowerRateHistory> getAllFlowerRateHistory();

	Optional<FlowerRateHistory> getFlowerRateHistoryById(Integer id);

	FlowerRateHistory saveFlowerRateHistory(FlowerRateHistory history);

	void deleteFlowerRateHistory(Integer id);

}
