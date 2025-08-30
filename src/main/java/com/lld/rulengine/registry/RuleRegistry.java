package com.lld.rulengine.registry;

import com.lld.rulengine.models.*;
import com.lld.rulengine.utils.ExpenseType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RuleRegistry {

    private static Map<ExpenseType, List<ExpenseRule>> expenseRules;
    private static Map<ExpenseType, List<TripRule>> tripRules;

    public static Map<ExpenseType, List<ExpenseRule>> getExpenseRules() {
        expenseRules = new HashMap<>();

        expenseRules.put(ExpenseType.RESTAURANT, List.of(new MaxAmountRule(75)));
        expenseRules.put(ExpenseType.AIRFARE, List.of(new DisallowRule()));
        expenseRules.put(ExpenseType.ENTERTAINMENT, List.of(new DisallowRule()));

        return expenseRules;
    }

    public static List<ExpenseRule> getAllExpenseRules() {
        return List.of(new MaxAmountRule(250));
    }

    public static List<TripRule> getTripRules() {
        return List.of(new MaxAmountTripRule(2000), new MaxCategoryAmountTripRule(ExpenseType.RESTAURANT, 1000));
    }
}
