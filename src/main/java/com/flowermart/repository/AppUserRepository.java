package com.flowermart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flowermart.entity.AppUsers;

public interface AppUserRepository extends JpaRepository<AppUsers, Integer>{

	Optional<AppUsers>findByUsername(String username);
}
