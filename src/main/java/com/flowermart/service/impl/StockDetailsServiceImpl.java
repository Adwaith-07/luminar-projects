package com.flowermart.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.flowermart.entity.StockDetails;
import com.flowermart.repository.StockDetailsRepository;
import com.flowermart.service.StockDetailsService;
@Service
public class StockDetailsServiceImpl implements StockDetailsService {

	private final StockDetailsRepository stockDetailsRepository;

	public StockDetailsServiceImpl(StockDetailsRepository stockDetailsRepository) {
	
		this.stockDetailsRepository = stockDetailsRepository;
	}
	@Override
    public Optional<StockDetails> getStockDetailsById(Integer id) {
        return stockDetailsRepository.findById(id);
    }

    @Override
    public StockDetails saveStockDetails(StockDetails stockDetails) {
        return stockDetailsRepository.save(stockDetails);
    }

    @Override
    public void deleteStockDetails(Integer id) {
        stockDetailsRepository.deleteById(id);
    }
	@Override
	public List<StockDetails> getAllStockDetails() {
		
		return stockDetailsRepository.findAll();
	}

	
	
}
