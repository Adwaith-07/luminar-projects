package com.flowermart.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="flower_stock_history")
public class FlowerStockHistory {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
@Column(name="stock_history_id")
private Integer stockHistoryId;
@Column(name = "flower_id")
private Integer flowerId;

@Column(name = "stock_date")
private LocalDateTime stockDate;

@Column(name = "stock_per_date")
private Float stockPerDate;

public Integer getStockHistoryId() {
	return stockHistoryId;
}

public void setStockHistoryId(Integer stockHistoryId) {
	this.stockHistoryId = stockHistoryId;
}

public Integer getFlowerId() {
	return flowerId;
}

public void setFlowerId(Integer flowerId) {
	this.flowerId = flowerId;
}

public LocalDateTime getStockDate() {
	return stockDate;
}

public void setStockDate(LocalDateTime stockDate) {
	this.stockDate = stockDate;
}

public Float getStockPerDate() {
	return stockPerDate;
}

public void setStockPerDate(Float stockPerDate) {
	this.stockPerDate = stockPerDate;
}


}
