package com.flowermart.service;

import java.util.List;
import java.util.Optional;

import com.flowermart.entity.Flower;

public interface FlowerService {

	List<Flower> getAllFlowers();

	Optional<Flower> getFlowerById(Integer id);

	Flower saveFlower(Flower flower);

	void deleteFlower(Integer id);

}
