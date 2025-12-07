package com.kashly.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kashly.model.RecurrenceRule;


public interface RecurrenceRuleRepository extends MongoRepository<RecurrenceRule, String> {

    List<RecurrenceRule> findByUserId(String userId);

    List<RecurrenceRule> findByUserIdAndActive(String userId, boolean active);

    Optional<RecurrenceRule> findByIdAndUserId(String id, String userId);
}