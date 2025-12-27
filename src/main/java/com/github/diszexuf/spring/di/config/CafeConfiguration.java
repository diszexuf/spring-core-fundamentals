package com.github.diszexuf.spring.di.config;

import com.github.diszexuf.spring.di.bean.Kitchen;
import com.github.diszexuf.spring.di.bean.Waiter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.github.diszexuf.spring.di")
public class CafeConfiguration {

    @Bean
    public Waiter waiter(Kitchen kitchen) {
        return new Waiter(kitchen);
    }
}
