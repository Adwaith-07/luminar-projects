package com.flowermart.service;

import java.util.List;
import java.util.Optional;

import com.flowermart.entity.SalesMainDetails;

public interface SalesMainDetailsService {

	List<SalesMainDetails> getAllSales();

	Optional<SalesMainDetails> getSaleById(Integer id);

	SalesMainDetails saveSale(SalesMainDetails sale);

	void deleteSale(Integer id);

}
