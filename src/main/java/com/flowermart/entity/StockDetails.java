package com.flowermart.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="stock_details")
public class StockDetails {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name="stock_id")
private Integer stockId;

@Column(name="flower_id")
private Integer flowerId;

@Column(name="flower_qty")
private Float flowerQty;

public Integer getStockId() {
	return stockId;
}

public void setStockId(Integer stockId) {
	this.stockId = stockId;
}

public Integer getFlowerId() {
	return flowerId;
}

public void setFlowerId(Integer flowerId) {
	this.flowerId = flowerId;
}

public Float getFlowerQty() {
	return flowerQty;
}

public void setFlowerQty(Float flowerQty) {
	this.flowerQty = flowerQty;
}

}
