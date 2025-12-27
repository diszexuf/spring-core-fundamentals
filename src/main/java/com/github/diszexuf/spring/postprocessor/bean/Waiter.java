package com.github.diszexuf.spring.postprocessor.bean;

import org.springframework.stereotype.Component;

@Component
public class Waiter {
    private boolean onDuty;

    public void takeOrder() {
        if (onDuty) {
            System.out.println("I can take order");
        } else {
            System.out.println("Im not on duty");
        }
    }

    public boolean isOnDuty() {
        return onDuty;
    }

    public void setOnDuty(boolean onDuty) {
        this.onDuty = onDuty;
    }
}
