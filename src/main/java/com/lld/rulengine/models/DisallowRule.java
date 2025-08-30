package com.lld.rulengine.models;

import java.util.Optional;

public class DisallowRule implements ExpenseRule {

    @Override
    public Optional<Violation> checkRule(Expense e) {
        return Optional.of(Violation.of("Expense of type " + e.type().name() +
                " cannot be reimbursed"));
    }
}
