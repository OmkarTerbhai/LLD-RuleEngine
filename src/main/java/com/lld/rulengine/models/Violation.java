package com.lld.rulengine.models;

import lombok.Getter;

@Getter
public class Violation {

    String msg;

    private Violation(String msg) {
        this.msg = msg;
    }

    public static Violation of(String msg) {
        return new Violation(msg);
    }
}
