package com.jenish.expensetracker;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ExpenseServiceImpl implements  ExpenseService{
    private final ExpenseRepository expenseRepository;
 public ExpenseServiceImpl(ExpenseRepository expenseRepository){
     this.expenseRepository=expenseRepository;
 }
    @Override
    public Expense createExpense(Expense expense) {
        return expenseRepository.save(expense);
    }


    @Override
    public Page<Expense> getAllExpense(Pageable pageable) {
        return expenseRepository.findActiveExpenses(pageable);
    }

    @Override
    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    @Override
    public Expense updateExpense(Expense expense) {
        return expenseRepository.save(expense);
    }
    @Override
    public void deleteExpenseById(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
//        expense.setStatus("INACTIVE");
        expenseRepository.save(expense);
    }

    @Override
    public Double getTotalExpense() {
        return expenseRepository.getTotalExpenseAmount();
    }
}
