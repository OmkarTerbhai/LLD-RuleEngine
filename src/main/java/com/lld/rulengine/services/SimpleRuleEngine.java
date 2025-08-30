package com.lld.rulengine.services;

import com.lld.rulengine.models.Expense;
import com.lld.rulengine.models.ExpenseRule;
import com.lld.rulengine.models.TripRule;
import com.lld.rulengine.models.Violation;
import com.lld.rulengine.registry.RuleRegistry;
import com.lld.rulengine.utils.ExpenseType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SimpleRuleEngine implements RuleEngine {

    @Override
    public List<Violation> evaluate(List<Expense> expenses, Map<ExpenseType, List<ExpenseRule>> expenseRules, List<ExpenseRule> allRules, List<TripRule> tripRules) {
        List<Violation> violations = new ArrayList<>();

        for(Expense ex : expenses) {
            List<ExpenseRule> typeRules = expenseRules.getOrDefault(ex.type(), List.of());

            checkTypeRules(ex, typeRules, violations);
            checkAllRules(ex, allRules, violations);
        }
        checkTripLevelViolations(expenses, tripRules, violations);

        return violations;
    }

    private void checkTripLevelViolations(List<Expense> ex, List<TripRule> tripRules, List<Violation> violations) {
        for(TripRule tr : tripRules) {
            Optional<Violation> violationOp = tr.checkRule(ex);
            violationOp.ifPresent(violations::add);
        }
    }

    private void checkAllRules(Expense ex, List<ExpenseRule> allExpenseRules, List<Violation> violations) {
        for(ExpenseRule rule : allExpenseRules) {
            Optional<Violation> violationOp = rule.checkRule(ex);
            violationOp.ifPresent(violations::add);
        }
    }

    private void checkTypeRules(Expense ex, List<ExpenseRule> typeRules, List<Violation> violations) {
        for(ExpenseRule rule : typeRules) {
            Optional<Violation> violationOp = rule.checkRule(ex);
            violationOp.ifPresent(violations::add);
        }
    }
}
