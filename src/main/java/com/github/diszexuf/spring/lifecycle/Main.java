package com.github.diszexuf.spring.lifecycle;

import com.github.diszexuf.spring.lifecycle.bean.CoffeeShop;
import com.github.diszexuf.spring.lifecycle.config.LifeCycleConfiguration;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(LifeCycleConfiguration.class);
        CoffeeShop shop = context.getBean(CoffeeShop.class);
//        shop.makeCoffee();
//        shop.makeCoffee("Latte");
//        shop.makeCoffee("Latte");
        shop.makeCoffee("Latte", "sugar");
        shop.makeCoffee("Latte", "milk");
        shop.makeCoffee("Latte", "non-existed");


        context.close();
    }
}
