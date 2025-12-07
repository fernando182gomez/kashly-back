package com.kashly.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateCategoryDTO {

	@NotBlank(message = "El nombre es requerido")
    private String name;

    @NotBlank(message = "El color es requerido")
    private String color;

    @NotBlank(message = "El icono es requerido")
    private String icon;

    @NotNull(message = "El tipo es requerido (INCOME o EXPENSE)")
    private TransactionType type;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	public TransactionType getType() {
		return type;
	}

	public void setType(TransactionType type) {
		this.type = type;
	}
    
    
}
