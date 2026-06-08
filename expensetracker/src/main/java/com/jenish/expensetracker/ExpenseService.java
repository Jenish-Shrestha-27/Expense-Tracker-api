package com.jenish.expensetracker;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ExpenseService {
Expense createExpense(Expense expense);
Page<Expense> getAllExpense(Pageable pageable);
Optional<Expense> getExpenseById(Long id);
Expense updateExpense(Expense expense);
void deleteExpenseById(Long id);
Double getTotalExpense();

}
