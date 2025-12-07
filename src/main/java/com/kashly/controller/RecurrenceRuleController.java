package com.kashly.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kashly.dto.ApiResponse;
import com.kashly.model.RecurrenceRule;
import com.kashly.repository.RecurrenceRuleRepository;

@RestController
@RequestMapping("/api/users/{userId}/recurrence-rules")
public class RecurrenceRuleController {

	@Autowired
	private RecurrenceRuleRepository recurrenceRuleRepository;

	@GetMapping
	public List<RecurrenceRule> getRecurrenceRules(@PathVariable("userId") String userId,
			@RequestParam(value = "active", required = false) Boolean active) {

		if (active != null) {
			return recurrenceRuleRepository.findByUserIdAndActive(userId, active);
		}

		return recurrenceRuleRepository.findByUserId(userId);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<RecurrenceRule>> getRecurrenceRuleById(@PathVariable("userId") String userId,
			@PathVariable("id") String id) {

		Optional<RecurrenceRule> ruleOpt = recurrenceRuleRepository.findByIdAndUserId(id, userId);

		if (!ruleOpt.isPresent()) {
			return getNoRuleResponse();
		}

		return ResponseEntity.ok(new ApiResponse<>(true, "Regla recurrente encontrada", ruleOpt.get()));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<RecurrenceRule>> createRecurrenceRule(@PathVariable("userId") String userId,
			@RequestBody RecurrenceRule rule) {

		rule.setId(null);
		rule.setUserId(userId);

		RecurrenceRule saved = recurrenceRuleRepository.save(rule);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Regla recurrente creada con éxito", saved));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<RecurrenceRule>> updateRecurrenceRule(@PathVariable("userId") String userId,
			@PathVariable("id") String id, @RequestBody RecurrenceRule updates) {

		Optional<RecurrenceRule> ruleOpt = recurrenceRuleRepository.findByIdAndUserId(id, userId);

		if (!ruleOpt.isPresent()) {
			return getNoRuleResponse();
		}

		RecurrenceRule existing = ruleOpt.get();

		existing.setCategoryId(updates.getCategoryId());
		existing.setType(updates.getType());
		existing.setDefaultAmount(updates.getDefaultAmount());
		existing.setDescription(updates.getDescription());
		existing.setStartDate(updates.getStartDate());
		existing.setEndDate(updates.getEndDate());
		existing.setFrequency(updates.getFrequency());
		existing.setInterval(updates.getInterval());
		existing.setDaysOfMonth(updates.getDaysOfMonth());
		existing.setMonthsOfYear(updates.getMonthsOfYear());
		existing.setActive(updates.isActive());

		RecurrenceRule updated = recurrenceRuleRepository.save(existing);

		return ResponseEntity.ok(new ApiResponse<>(true, "Regla recurrente actualizada con éxito", updated));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<RecurrenceRule>> deleteRecurrenceRule(@PathVariable("userId") String userId,
			@PathVariable("id") String id) {

		Optional<RecurrenceRule> ruleOpt = recurrenceRuleRepository.findByIdAndUserId(id, userId);

		if (!ruleOpt.isPresent()) {
			return getNoRuleResponse();
		}

		recurrenceRuleRepository.delete(ruleOpt.get());

		return ResponseEntity.ok(new ApiResponse<>(true, "Regla recurrente eliminada con éxito", ruleOpt.get()));
	}

	private ResponseEntity<ApiResponse<RecurrenceRule>> getNoRuleResponse() {
		return new ResponseEntity<>(
				new ApiResponse<>(false, "La regla recurrente no existe o no pertenece al usuario", null),
				HttpStatus.NOT_FOUND);
	}
}
