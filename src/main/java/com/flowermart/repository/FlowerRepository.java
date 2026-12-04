package com.flowermart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flowermart.entity.Flower;

public interface FlowerRepository extends JpaRepository<Flower,Integer>{

}
