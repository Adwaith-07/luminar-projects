package com.flowermart.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="sales_sub_items_details")
public class SalesSubItemsDetails {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
@Column(name="sales_item_id")
private Integer salesItemId;
@Column(name = "sale_id")
private Integer saleId;

@Column(name = "flower_id")
private Integer flowerId;

@Column(name = "quantity")
private Float quantity;

public Integer getSalesItemId() {
	return salesItemId;
}

public void setSalesItemId(Integer salesItemId) {
	this.salesItemId = salesItemId;
}

public Integer getSaleId() {
	return saleId;
}

public void setSaleId(Integer saleId) {
	this.saleId = saleId;
}

public Integer getFlowerId() {
	return flowerId;
}

public void setFlowerId(Integer flowerId) {
	this.flowerId = flowerId;
}

public Float getQuantity() {
	return quantity;
}

public void setQuantity(Float quantity) {
	this.quantity = quantity;
}
}
