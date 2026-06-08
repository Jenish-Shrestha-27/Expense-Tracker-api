package com.jenish.expensetracker;

import com.jenish.expensetracker.dtos.ExpenseRequest;
import com.jenish.expensetracker.dtos.ExpenseResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("api/v1/expenses")
public class ExpenseController {

    private final ExpenseFacade expenseFacade;

    public ExpenseController(ExpenseFacade expenseFacade) {
        this.expenseFacade = expenseFacade;
    }

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(@Valid @RequestBody ExpenseRequest dto) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseFacade.createExpense(dto));
    }

    @GetMapping
    public ResponseEntity<Page<ExpenseResponse>> getAllExpense(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseFacade.getAllExpense(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable Long id) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseFacade.findActiveById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpenseById(
            @PathVariable Long id,
            @RequestBody ExpenseRequest dto) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseFacade.updateExpense(id, dto));
    }

    @GetMapping("/total")
    public ResponseEntity<Double> getTotalExpense() {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseFacade.getTotalExpense());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        expenseFacade.deleteExpenseById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
}