package com.kashly.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.kashly.model.Transaction;

public interface TransactionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findByUserId(String userId);

    List<Transaction> findByUserIdAndOperationDateBetween(String userId, LocalDate from, LocalDate to);
    
    @Query("{ 'userId': ?0, 'operationDate': { $gte: ?1, $lte: ?2 } }")
    List<Transaction> findByUserIdAndOperationDateBetweenInclusive(
            String userId,
            LocalDate from,
            LocalDate to
    );

    List<Transaction> findByUserIdAndRecurrenceId(String userId, String recurrenceId);

    Optional<Transaction> findByIdAndUserId(String id, String userId);
}