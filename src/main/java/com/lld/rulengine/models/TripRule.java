package com.lld.rulengine.models;

import java.util.List;
import java.util.Optional;

public interface TripRule {

    Optional<Violation> checkRule(List<Expense> expenses);
}
