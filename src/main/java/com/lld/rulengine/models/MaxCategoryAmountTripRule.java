package com.lld.rulengine.models;

import com.lld.rulengine.utils.ExpenseType;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MaxCategoryAmountTripRule implements TripRule {
    int maxAmt;
    ExpenseType expenseType;

    public MaxCategoryAmountTripRule(ExpenseType type, int amt) {
        this.expenseType = type;
        this.maxAmt = amt;
    }
    @Override
    public Optional<Violation> checkRule(List<Expense> expenses) {
        Map<Integer, Double> tripSum = expenses.stream().filter(e -> e.type().equals(expenseType)).collect(Collectors.groupingBy(
                Expense::tripId, Collectors.summingDouble(Expense::amount)
        ));

        for(Map.Entry<Integer, Double> mp : tripSum.entrySet()) {
            if(mp.getValue() > maxAmt) {
                return Optional.of(Violation.of("Max trip amount exceeded for trip id " + mp.getKey()));
            }
        }
        return Optional.empty();
    }
}
