package com.lld.rulengine.models;

import com.lld.rulengine.utils.ExpenseType;


public record Expense(
        int id,
        int tripId,
        double amount,
        ExpenseType type
        ) {

}
