package com.flowermart.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.flowermart.entity.SalesSubItemsDetails;
import com.flowermart.repository.SalesSubItemsDetailsRepository;
import com.flowermart.service.SalesSubItemsDetailsService;
@Service	
public class SalesSubItemDetailsServiceImpl implements SalesSubItemsDetailsService {
	private final SalesSubItemsDetailsRepository salesSubItemDetailsRepository;

    public SalesSubItemDetailsServiceImpl(
            SalesSubItemsDetailsRepository salesSubItemDetailsRepository) {
        this.salesSubItemDetailsRepository = salesSubItemDetailsRepository;
    }

    @Override
    public List<SalesSubItemsDetails> getAllSalesItems() {
        return salesSubItemDetailsRepository.findAll();
    }

    @Override
    public Optional<SalesSubItemsDetails> getSalesItemById(Integer id) {
        return salesSubItemDetailsRepository.findById(id);
    }

    @Override
    public SalesSubItemsDetails saveSalesItem(SalesSubItemsDetails item) {
        return salesSubItemDetailsRepository.save(item);
    }

    @Override
    public void deleteSalesItem(Integer id) {
        salesSubItemDetailsRepository.deleteById(id);
    }
}
