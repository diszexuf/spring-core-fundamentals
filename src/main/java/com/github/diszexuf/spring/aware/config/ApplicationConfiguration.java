package com.github.diszexuf.spring.aware.config;

import com.github.diszexuf.spring.aware.bean.Chef;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.github.diszexuf.spring.aware")
public class ApplicationConfiguration {

    @Bean
    public Chef restaurantChef() {
        return new Chef();
    }
}
