package com.flowermart.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.flowermart.entity.FlowerRateHistory;
import com.flowermart.repository.FlowerRateHistoryRepository;
import com.flowermart.service.FlowerRateHistoryService;
@Service
public class FlowerRateHistoryServiceImpl implements FlowerRateHistoryService{


private final FlowerRateHistoryRepository flowerRateHistoryRepository ;
public FlowerRateHistoryServiceImpl(FlowerRateHistoryRepository flowerRateHistoryRepository) {
	
	this.flowerRateHistoryRepository = flowerRateHistoryRepository;
}

@Override
public List<FlowerRateHistory> getAllFlowerRateHistory() {
    return flowerRateHistoryRepository.findAll();
}

@Override
public Optional<FlowerRateHistory> getFlowerRateHistoryById(Integer id) {
    return flowerRateHistoryRepository.findById(id);
}

@Override
public FlowerRateHistory saveFlowerRateHistory(FlowerRateHistory history) {
    return flowerRateHistoryRepository.save(history);
}

@Override
public void deleteFlowerRateHistory(Integer id) {
    flowerRateHistoryRepository.deleteById(id);
}
}
