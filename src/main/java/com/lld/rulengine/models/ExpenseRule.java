package com.lld.rulengine.models;

import java.util.Optional;

public interface ExpenseRule {

    Optional<Violation> checkRule(Expense e);
}
