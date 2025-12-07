package com.kashly.model;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.kashly.dto.RecurrenceFrequency;
import com.kashly.dto.TransactionType;

@Document(collection = "RecurrenceRule")
public class RecurrenceRule {

    @Id
    private String id;

    private String userId;
    private String categoryId;
    private TransactionType type;
    private BigDecimal defaultAmount;
    private String description;

    private LocalDate startDate;      
    private LocalDate endDate;        // opcional

    private RecurrenceFrequency frequency; // MONTHLY, YEARLY, etc.
    private int interval;                   // cada 1 mes, cada 2 meses, etc.

    private List<DayOfWeek> daysOfWeek;
    private List<Integer> daysOfMonth;      // [1], [20], [1, 15], etc.
    private List<Integer> monthsOfYear;     // [3], [3, 9], etc. para anuales

    private boolean active = true;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}

	public TransactionType getType() {
		return type;
	}

	public void setType(TransactionType type) {
		this.type = type;
	}

	public BigDecimal getDefaultAmount() {
		return defaultAmount;
	}

	public void setDefaultAmount(BigDecimal defaultAmount) {
		this.defaultAmount = defaultAmount;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public RecurrenceFrequency getFrequency() {
		return frequency;
	}

	public void setFrequency(RecurrenceFrequency frequency) {
		this.frequency = frequency;
	}

	public int getInterval() {
		return interval;
	}

	public void setInterval(int interval) {
		this.interval = interval;
	}

	public List<Integer> getDaysOfMonth() {
		return daysOfMonth;
	}

	public void setDaysOfMonth(List<Integer> daysOfMonth) {
		this.daysOfMonth = daysOfMonth;
	}

	public List<Integer> getMonthsOfYear() {
		return monthsOfYear;
	}

	public void setMonthsOfYear(List<Integer> monthsOfYear) {
		this.monthsOfYear = monthsOfYear;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public List<DayOfWeek> getDaysOfWeek() {
		return daysOfWeek;
	}

	public void setDaysOfWeek(List<DayOfWeek> daysOfWeek) {
		this.daysOfWeek = daysOfWeek;
	}

    
}