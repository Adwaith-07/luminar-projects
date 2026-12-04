package com.flowermart.service;

import java.util.Optional;

import com.flowermart.entity.AppUsers;

public interface AppUserService  {
	Optional<AppUsers>findByUsername(String username);
}
