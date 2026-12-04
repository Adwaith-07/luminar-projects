package com.flowermart.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.flowermart.entity.AppUsers;
import com.flowermart.repository.AppUserRepository;
import com.flowermart.service.AppUserService;

@Service
public class AppUserServiceImpl implements AppUserService{
private final AppUserRepository appUserRepository;

public AppUserServiceImpl(AppUserRepository appUserRepository) {
	this.appUserRepository=appUserRepository;
}
	@Override
	public Optional<AppUsers> findByUsername(String username) {
		
		return appUserRepository.findByUsername(username);
	}

}
