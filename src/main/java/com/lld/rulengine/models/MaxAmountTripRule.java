package com.lld.rulengine.models;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MaxAmountTripRule implements TripRule {

    int maxAmt;

    public MaxAmountTripRule(int amt) {
        this.maxAmt = amt;
    }
    @Override
    public Optional<Violation> checkRule(List<Expense> expenses) {
        Map<Integer, Double> tripSum = expenses.stream().collect(Collectors.groupingBy(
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
