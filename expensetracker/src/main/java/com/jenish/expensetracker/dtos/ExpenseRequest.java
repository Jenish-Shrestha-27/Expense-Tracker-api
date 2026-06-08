package com.jenish.expensetracker.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ExpenseRequest(

        @NotBlank(message = "Title cannot be empty")
        String title,

        @Positive(message = "Amount must be positive")
        Float amount,

        @NotBlank(message = "Category cannot be empty")
        String category

) {}
