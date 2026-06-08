package com.jenish.expensetracker.mapper;

import com.jenish.expensetracker.Expense;
import com.jenish.expensetracker.dtos.ExpenseRequest;
import com.jenish.expensetracker.dtos.ExpenseResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-05T09:25:50+0545",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.11 (Oracle Corporation)"
)
@Component
public class ExpenseMapperImpl implements ExpenseMapper {

    @Override
    public Expense toEntity(ExpenseRequest request) {
        if ( request == null ) {
            return null;
        }

        Expense expense = new Expense();

        expense.setTitle( request.title() );
        expense.setAmount( request.amount() );
        expense.setCategory( request.category() );

        return expense;
    }

    @Override
    public ExpenseResponse toDto(Expense expense) {
        if ( expense == null ) {
            return null;
        }

        Long id = null;
        String title = null;
        String category = null;
        Float amount = null;
        String status = null;

        id = expense.getId();
        title = expense.getTitle();
        category = expense.getCategory();
        amount = expense.getAmount();
        status = expense.getStatus();

        ExpenseResponse expenseResponse = new ExpenseResponse( id, title, category, amount, status );

        return expenseResponse;
    }

    @Override
    public void updateExpenseFromDto(ExpenseRequest request, Expense expense) {
        if ( request == null ) {
            return;
        }

        if ( request.title() != null ) {
            expense.setTitle( request.title() );
        }
        if ( request.amount() != null ) {
            expense.setAmount( request.amount() );
        }
        if ( request.category() != null ) {
            expense.setCategory( request.category() );
        }
    }
}
