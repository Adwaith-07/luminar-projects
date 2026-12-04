package com.flowermart.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.flowermart.entity.Flower;
import com.flowermart.repository.FlowerRepository;
import com.flowermart.service.FlowerService;

@Service
public class FlowerServiceImpl implements FlowerService {
	private final FlowerRepository flowerRepository;

    public FlowerServiceImpl(FlowerRepository flowerRepository) {
        this.flowerRepository = flowerRepository;
    }

    @Override
    public List<Flower> getAllFlowers() {
        return flowerRepository.findAll();
    }

    @Override
    public Optional<Flower> getFlowerById(Integer id) {
        return flowerRepository.findById(id);
    }

    @Override
    public Flower saveFlower(Flower flower) {
        return flowerRepository.save(flower);
    }

    @Override
    public void deleteFlower(Integer id) {
        flowerRepository.deleteById(id);
    }

}
