package com.flowermart.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.flowermart.entity.FlowerStockHistory;
import com.flowermart.repository.FlowerStockHistoryRepository;
import com.flowermart.service.FlowerStockHistoryService;
@Service
public class FlowerStockHistoryServiceImpl implements FlowerStockHistoryService {
	private final FlowerStockHistoryRepository flowerStockHistoryRepository;

    public FlowerStockHistoryServiceImpl(
            FlowerStockHistoryRepository flowerStockHistoryRepository) {
        this.flowerStockHistoryRepository = flowerStockHistoryRepository;
    }

    @Override
    public List<FlowerStockHistory> getAllFlowerStockHistory() {
        return flowerStockHistoryRepository.findAll();
    }

    @Override
    public Optional<FlowerStockHistory> getFlowerStockHistoryById(Integer id) {
        return flowerStockHistoryRepository.findById(id);
    }

    @Override
    public FlowerStockHistory saveFlowerStockHistory(FlowerStockHistory history) {
        return flowerStockHistoryRepository.save(history);
    }

    @Override
    public void deleteFlowerStockHistory(Integer id) {
        flowerStockHistoryRepository.deleteById(id);
    }

}
