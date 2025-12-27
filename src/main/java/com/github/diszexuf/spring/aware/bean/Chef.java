package com.github.diszexuf.spring.aware.bean;

import org.springframework.beans.factory.BeanNameAware;

public class Chef implements BeanNameAware {

    private String chefName;

    @Override
    public void setBeanName(String name) {
        this.chefName = name;
    }

    public void cook(String dish) {
        System.out.println("Cooking "+ dish + ". Name is " + chefName);
    }
}
