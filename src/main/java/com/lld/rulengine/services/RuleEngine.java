package com.lld.rulengine.services;

import com.lld.rulengine.models.Expense;
import com.lld.rulengine.models.ExpenseRule;
import com.lld.rulengine.models.TripRule;
import com.lld.rulengine.models.Violation;
import com.lld.rulengine.utils.ExpenseType;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface RuleEngine {

    List<Violation> evaluate(List<Expense> expenses,
                                 Map<ExpenseType, List<ExpenseRule>> expenseRules,
                                 List<ExpenseRule> allRules,
                                 List<TripRule> tripRules);
}
