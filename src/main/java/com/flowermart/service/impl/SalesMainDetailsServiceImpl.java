package com.flowermart.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.flowermart.entity.SalesMainDetails;
import com.flowermart.repository.SalesMainDetailsRepository;
import com.flowermart.service.SalesMainDetailsService;
@Service
public class SalesMainDetailsServiceImpl implements SalesMainDetailsService {
private final SalesMainDetailsRepository salesMainDetailsRepository;

public SalesMainDetailsServiceImpl(SalesMainDetailsRepository salesMainDetailsRepository) {
	
	this.salesMainDetailsRepository = salesMainDetailsRepository;
}
@Override
public List<SalesMainDetails> getAllSales() {
    return salesMainDetailsRepository.findAll();
}

@Override
public Optional<SalesMainDetails> getSaleById(Integer id) {
    return salesMainDetailsRepository.findById(id);
}

@Override
public SalesMainDetails saveSale(SalesMainDetails sale) {
    return salesMainDetailsRepository.save(sale);
}

@Override
public void deleteSale(Integer id) {
    salesMainDetailsRepository.deleteById(id);
}
}
