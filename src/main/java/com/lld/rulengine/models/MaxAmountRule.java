package com.lld.rulengine.models;

import java.util.Optional;

public class MaxAmountRule implements ExpenseRule{

    int maxAmt;

    public MaxAmountRule(int amt) {
        this.maxAmt = amt;
    }

    @Override
    public Optional<Violation> checkRule(Expense e) {
        if(e.amount() > maxAmt) {
            return Optional.of(Violation.of("Expense amount " + e.amount() +
                    " exceeds max amount " + maxAmt));
        }
        return Optional.empty();
    }
}
