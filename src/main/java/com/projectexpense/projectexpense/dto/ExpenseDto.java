package com.projectexpense.projectexpense.dto;
import com.projectexpense.projectexpense.validation.ValidDateRange;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class ExpenseDto {

    @NotBlank(message = "Title is mandatory")
    private String title;

    @Positive(message = "Amount must be greater than zero")
    private double amount;

    @NotBlank(message = "Category is mandatory")
    private String category;

    @NotNull(message = "Date is mandatory")
  
    @ValidDateRange(maxPastDays = 90, maxFutureDays = 30,
                    message = "Date must be within the last year and not more than 30 days in the future")
    private LocalDate date;

    private String note;

    @NotNull(message = "User ID is mandatory")
    private Long userId;  // New field linking to user

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }


    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

}
