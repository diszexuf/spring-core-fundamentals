package com.github.diszexuf.spring.scope;

import com.github.diszexuf.spring.scope.bean.ObjectProviderExample;
import com.github.diszexuf.spring.scope.bean.OrderProcessor;
import com.github.diszexuf.spring.scope.config.RestaurantConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class RestaurantApplication {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(RestaurantConfig.class);

        ObjectProviderExample objectProviderExample = context.getBean(ObjectProviderExample.class);
        objectProviderExample.getAndCompareHeadChef();
        objectProviderExample.getAndCompareWaiter();

        OrderProcessor processor = context.getBean(OrderProcessor.class);
        processor.processOrder("Coffee", 9);

    }
}
