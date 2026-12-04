package com.flowermart.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="sale_main_details")
public class SalesMainDetails {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
@Column(name="sale_id")
private Integer saleId;

@Column(name = "customer_id")
private Integer customerId;

@Column(name = "bill_no")
private Integer billNo;

@Column(name = "sale_date")
private LocalDateTime saleDate;

@Column(name = "sale_total_amt")
private Float saleTotalAmt;

public Integer getSaleId() {
	return saleId;
}

public void setSaleId(Integer saleId) {
	this.saleId = saleId;
}

public Integer getCustomerId() {
	return customerId;
}

public void setCustomerId(Integer customerId) {
	this.customerId = customerId;
}

public Integer getBillNo() {
	return billNo;
}

public void setBillNo(Integer billNo) {
	this.billNo = billNo;
}

public LocalDateTime getSaleDate() {
	return saleDate;
}

public void setSaleDate(LocalDateTime saleDate) {
	this.saleDate = saleDate;
}

public Float getSaleTotalAmt() {
	return saleTotalAmt;
}

public void setSaleTotalAmt(Float saleTotalAmt) {
	this.saleTotalAmt = saleTotalAmt;
}
}
