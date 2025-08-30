package com.lld.rulengine.utils;

import com.lld.rulengine.models.Expense;

public enum ExpenseType {
    RESTAURANT("Restaurant"),
    ACCOMODATION("Accomodation"),
    TRAVEL("Travel"),
    ENTERTAINMENT("Entertainment"),
    AIRFARE("Airfare");

    String name;

    ExpenseType(String airfare) {
    }

    public static ExpenseType getType(String name) {
        for(ExpenseType s : ExpenseType.values()) {
            if(s.name.equals(name))
                return s;
        }
        return null;
    }
}
