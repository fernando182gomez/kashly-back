package com.kashly.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kashly.model.User;

public interface UserRepository extends MongoRepository<User, String> {
	Optional<User> findByUser(String user);
}
