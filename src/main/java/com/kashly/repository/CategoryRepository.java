package com.kashly.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kashly.dto.TransactionType;
import com.kashly.model.Category;

public interface CategoryRepository extends MongoRepository<Category, String> {
	List<Category> findByUserId(String userId);
	
	List<Category> findByUserIdAndType(String userId, TransactionType type);

	Optional<Category> findByIdAndUserId(String id, String userId);

	void deleteByIdAndUserId(String id, String userId);
}
