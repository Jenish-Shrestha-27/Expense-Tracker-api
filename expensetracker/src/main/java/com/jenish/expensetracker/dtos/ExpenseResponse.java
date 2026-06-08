package com.jenish.expensetracker.dtos;

public record ExpenseResponse(

        Long id,

        String title,

        String category,

        Float amount,

        String status
) {
}