package com.flowermart.service;

import java.util.List;
import java.util.Optional;

import com.flowermart.entity.SalesSubItemsDetails;

public interface SalesSubItemsDetailsService {

	List<SalesSubItemsDetails> getAllSalesItems();

	SalesSubItemsDetails saveSalesItem(SalesSubItemsDetails item);

	void deleteSalesItem(Integer id);

	Optional<SalesSubItemsDetails> getSalesItemById(Integer id);

}
