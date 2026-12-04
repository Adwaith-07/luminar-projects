package com.flowermart.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="customers")
public class Customers {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
@Column(name="customer_id")
private Integer customerId;

@Column(name = "customer_name", length = 45)
private String customerName;

@Column(name = "customer_address", length = 90)
private String customerAddress;

@Column(name = "customer_mobile", length = 20)
private String customerMobile;

public Integer getCustomerId() {
	return customerId;
}

public void setCustomerId(Integer customerId) {
	this.customerId = customerId;
}

public String getCustomerName() {
	return customerName;
}

public void setCustomerName(String customerName) {
	this.customerName = customerName;
}

public String getCustomerAddress() {
	return customerAddress;
}

public void setCustomerAddress(String customerAddress) {
	this.customerAddress = customerAddress;
}

public String getCustomerMobile() {
	return customerMobile;
}

public void setCustomerMobile(String customerMobile) {
	this.customerMobile = customerMobile;
}
}
