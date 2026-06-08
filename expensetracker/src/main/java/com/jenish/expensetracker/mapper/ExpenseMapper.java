package com.jenish.expensetracker.mapper;
import com.jenish.expensetracker.Expense;
import com.jenish.expensetracker.dtos.ExpenseRequest;
import com.jenish.expensetracker.dtos.ExpenseResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

    @Mapping(target = "status", ignore = true)
    Expense toEntity(ExpenseRequest request);

    ExpenseResponse toDto(Expense expense);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateExpenseFromDto(
            ExpenseRequest request,
            @MappingTarget Expense expense
    );
}


