package com.github.diszexuf.spring.event;

import com.github.diszexuf.spring.event.config.ApplicationConfig;
import com.github.diszexuf.spring.event.events.bean.Restaurant;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
//        context.start();
//        context.stop();

        Restaurant restaurant = context.getBean(Restaurant.class);
        restaurant.placeOrder("Salad");
        restaurant.placeOrder("Pasta");
    }
}
