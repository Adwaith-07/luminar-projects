package com.flowermart.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="flower_rate_history")
public class FlowerRateHistory {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
@Column(name="flower_rate_id")
private Integer flowerRateId;

@Column(name="flower_id")
private Integer flowerId;
@Column(name="date_flower_rate")
private LocalDateTime DateFlowerRate;
@Column(name="flower_rate")
private Float flowerRate;
public Integer getFlowerRateId() {
	return flowerRateId;
}
public void setFlowerRateId(Integer flowerRateId) {
	this.flowerRateId = flowerRateId;
}
public Integer getFlowerId() {
	return flowerId;
}
public void setFlowerId(Integer flowerId) {
	this.flowerId = flowerId;
}
public LocalDateTime getDateFlowerRate() {
	return DateFlowerRate;
}
public void setDateFlowerRate(LocalDateTime dateFlowerRate) {
	DateFlowerRate = dateFlowerRate;
}
public Float getFlowerRate() {
	return flowerRate;
}
public void setFlowerRate(Float flowerRate) {
	this.flowerRate = flowerRate;
}
}

