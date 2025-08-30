package com.lld.rulengine;

import com.lld.rulengine.models.Expense;
import com.lld.rulengine.services.RuleManagerRunner;
import com.lld.rulengine.services.SimpleRuleEngine;
import com.lld.rulengine.utils.ExpenseType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class RulengineApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(RulengineApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Expense e1 = new Expense(1, 12, 64, ExpenseType.AIRFARE);
		Expense e2 = new Expense(2, 12, 78, ExpenseType.RESTAURANT);

		List<Expense> expenseList = List.of(e1, e2);

		new RuleManagerRunner(new SimpleRuleEngine()).run(expenseList);
	}

}
