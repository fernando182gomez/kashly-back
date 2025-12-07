package com.kashly.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kashly.dto.ApiResponse;
import com.kashly.dto.CreateCategoryDTO;
import com.kashly.dto.TransactionType;
import com.kashly.model.Category;
import com.kashly.repository.CategoryRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users/{userId}/categories")
public class CategoryController {

	@Autowired
	private CategoryRepository repository;

	@GetMapping
	public List<Category> getCategoriesByUser(@PathVariable("userId") String userId,
			@RequestParam(value = "type", required = false) TransactionType type) {
		
		if (type != null) {
            return repository.findByUserIdAndType(userId, type);
        }
		
		return repository.findByUserId(userId);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Category>> getCategoryById(@PathVariable("userId") String userId,
			@PathVariable("id") String id) {

		Optional<Category> categoryOpt = repository.findByIdAndUserId(id, userId);

		if (!categoryOpt.isPresent()) {
			return getNoCategoryResponse();
		}

		return ResponseEntity.ok(new ApiResponse<>(true, "Categoría encontrada", categoryOpt.get()));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<Category>> createCategory(@PathVariable("userId") String userId,
			@Valid @RequestBody CreateCategoryDTO dto) {

		Category category = new Category();
		category.setId(null);
		category.setUserId(userId);
		category.setName(dto.getName());
		category.setColor(dto.getColor());
		category.setIcon(dto.getIcon());
		category.setType(dto.getType());

		Category saved = repository.save(category);

		return ResponseEntity.ok(new ApiResponse<>(true, "Categoría creada con éxito", saved));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<Category>> updateCategory(@PathVariable("userId") String userId,
			@PathVariable("id") String id, @RequestBody Category updates) {

		Optional<Category> categoryOpt = repository.findByIdAndUserId(id, userId);

		if (!categoryOpt.isPresent()) {
			return getNoCategoryResponse();
		}

		Category existing = categoryOpt.get();
		existing.setName(updates.getName());
		existing.setColor(updates.getColor());
		existing.setIcon(updates.getIcon());

		Category updated = repository.save(existing);

		return ResponseEntity.ok(new ApiResponse<>(true, "Categoría actualizada con éxito", updated));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Category>> deleteCategory(@PathVariable("userId") String userId,
			@PathVariable("id") String id) {

		Optional<Category> categoryOpt = repository.findByIdAndUserId(id, userId);

		if (!categoryOpt.isPresent()) {
			return getNoCategoryResponse();
		}

		repository.delete(categoryOpt.get());
		return ResponseEntity.ok(new ApiResponse<>(true, "Categoría eliminada con éxito", categoryOpt.get()));
	}

	private ResponseEntity<ApiResponse<Category>> getNoCategoryResponse() {
		return new ResponseEntity<>(new ApiResponse<>(false, "La categoría no existe o no pertenece al usuario", null),
				HttpStatus.NOT_FOUND);
	}

}
