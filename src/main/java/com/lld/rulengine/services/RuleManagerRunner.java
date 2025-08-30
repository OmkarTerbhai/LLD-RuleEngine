package com.lld.rulengine.services;

import com.lld.rulengine.models.Expense;
import com.lld.rulengine.models.Violation;
import com.lld.rulengine.registry.RuleRegistry;

import java.util.List;

public class RuleManagerRunner {

    private final RuleEngine ruleEngine;

    public RuleManagerRunner(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    public void run(List<Expense> expense) {
        List<Violation> violations = ruleEngine.evaluate(expense, RuleRegistry.getExpenseRules(),
                RuleRegistry.getAllExpenseRules(),
                RuleRegistry.getTripRules());

        for(Violation v : violations) {
            System.out.println(v.getMsg());
        }
    }
}
