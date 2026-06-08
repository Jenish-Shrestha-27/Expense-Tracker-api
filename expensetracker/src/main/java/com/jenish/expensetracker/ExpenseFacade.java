package com.jenish.expensetracker;

import com.jenish.expensetracker.dtos.ExpenseRequest;
import com.jenish.expensetracker.dtos.ExpenseResponse;
import com.jenish.expensetracker.exception.ExpenseNotFoundException;
import com.jenish.expensetracker.exception.InsufficientBalanceException;
import com.jenish.expensetracker.mapper.ExpenseMapper;
import org.springframework.stereotype.Component;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;


@Component
@Transactional
public class ExpenseFacade {

    private final ExpenseMapper expenseMapper;
    private final ExpenseService expenseService;
    private final WalletService walletService;
    private final WalletFacade walletFacade;

    public ExpenseFacade(ExpenseMapper expenseMapper, ExpenseService expenseService,
                         WalletService walletService, WalletFacade walletFacade) {
        this.expenseMapper = expenseMapper;
        this.expenseService = expenseService;
        this.walletService = walletService;
        this.walletFacade = walletFacade;
    }

    public ExpenseResponse createExpense(ExpenseRequest request) {

        Wallet wallet = walletService.getWallet();

        if (wallet.getBalance() < request.amount()) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        Expense expense = expenseMapper.toEntity(request);
        expense.setStatus("ACTIVE");
        Expense saved = expenseService.createExpense(expense);

        walletFacade.deductMoney(request.amount());

        return expenseMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public Page<ExpenseResponse> getAllExpense(Pageable pageable) {

        return expenseService.getAllExpense(pageable)
                .map(expenseMapper::toDto);
    }

    @Transactional(readOnly = true)
    public ExpenseResponse findActiveById(Long id) {
        Expense expense = expenseService.getExpenseById(id)
                .orElseThrow(() ->  new ExpenseNotFoundException("Expense not found with id: " + id));

        return expenseMapper.toDto(expense);
    }

    public void deleteExpenseById(Long id) {

        Expense expense = expenseService.getExpenseById(id)
                .orElseThrow(() ->
                        new ExpenseNotFoundException("Expense not found")
                );

        walletFacade.addMoney(expense.getAmount());

        expense.setStatus("INACTIVE");

        expenseService.updateExpense(expense);
    }

    public ExpenseResponse updateExpense(Long id, ExpenseRequest request) {

        Expense existing = expenseService.getExpenseById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with id: " + id));

        Wallet wallet = walletService.getWallet();

        float newAmount = request.amount();
        float oldAmount = existing.getAmount();

        float difference = newAmount - oldAmount;


        if (difference > 0) {
            if (difference > wallet.getBalance()) {
                throw new InsufficientBalanceException("Not enough wallet balance to increase expense");
            }
            wallet.setBalance(wallet.getBalance() - difference);
        }


        else if (difference < 0) {
            wallet.setBalance(wallet.getBalance() + Math.abs(difference));
        }


        walletService.save(wallet);

        expenseMapper.updateExpenseFromDto(request, existing);

        Expense updated = expenseService.updateExpense(existing);

        return expenseMapper.toDto(updated);
    }

    public Double getTotalExpense() {
        Double total = expenseService.getTotalExpense();


        return total != null ? total : 0.0;
    }
}
