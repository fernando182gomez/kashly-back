package com.kashly.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kashly.dto.ApiResponse;
import com.kashly.model.Transaction;
import com.kashly.dto.TransactionStatus;
import com.kashly.repository.TransactionRepository;

@RestController
@RequestMapping("/api/users/{userId}/transactions")
public class TransactionController {

	@Autowired
	private TransactionRepository transactionRepository;

	@GetMapping
	public List<Transaction> getTransactionsByUser(@PathVariable("userId") String userId,
			@RequestParam(value = "from", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
			@RequestParam(value = "to", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
		
		System.out.println(">>> userId = " + userId);
	    System.out.println(">>> from   = " + from);
	    System.out.println(">>> to     = " + to);

		if (from != null && to != null) {
			return transactionRepository.findByUserIdAndOperationDateBetweenInclusive(userId, from, to);
		}

		return transactionRepository.findByUserId(userId);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Transaction>> getTransactionById(@PathVariable("userId") String userId,
			@PathVariable("id") String id) {

		Optional<Transaction> txOpt = transactionRepository.findByIdAndUserId(id, userId);

		if (!txOpt.isPresent()) {
			return getNoTransactionResponse();
		}

		return ResponseEntity.ok(new ApiResponse<>(true, "Transacción encontrada", txOpt.get()));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<Transaction>> createTransaction(@PathVariable("userId") String userId,
			@RequestBody Transaction tx) {

		tx.setId(null);
		tx.setUserId(userId);

		if (tx.getStatus() == null) {
			tx.setStatus(TransactionStatus.CONFIRMED);
		}

		Transaction saved = transactionRepository.save(tx);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Transacción creada con éxito", saved));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<Transaction>> updateTransaction(@PathVariable("userId") String userId,
			@PathVariable("id") String id, @RequestBody Transaction updates) {

		Optional<Transaction> txOpt = transactionRepository.findByIdAndUserId(id, userId);

		if (!txOpt.isPresent()) {
			return getNoTransactionResponse();
		}

		Transaction existing = txOpt.get();

		existing.setCategoryId(updates.getCategoryId());
		existing.setType(updates.getType());
		existing.setAmount(updates.getAmount());
		existing.setOperationDate(updates.getOperationDate());
		existing.setDescription(updates.getDescription());
		existing.setRecurrenceId(updates.getRecurrenceId());

		if (updates.getStatus() != null) {
			existing.setStatus(updates.getStatus());
		}

		Transaction updated = transactionRepository.save(existing);

		return ResponseEntity.ok(new ApiResponse<>(true, "Transacción actualizada con éxito", updated));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Transaction>> deleteTransaction(@PathVariable("userId") String userId,
			@PathVariable("id") String id) {

		Optional<Transaction> txOpt = transactionRepository.findByIdAndUserId(id, userId);

		if (!txOpt.isPresent()) {
			return getNoTransactionResponse();
		}

		transactionRepository.delete(txOpt.get());

		return ResponseEntity.ok(new ApiResponse<>(true, "Transacción eliminada con éxito", txOpt.get()));
	}

	private ResponseEntity<ApiResponse<Transaction>> getNoTransactionResponse() {
		return new ResponseEntity<>(
				new ApiResponse<>(false, "La transacción no existe o no pertenece al usuario", null),
				HttpStatus.NOT_FOUND);
	}
}
