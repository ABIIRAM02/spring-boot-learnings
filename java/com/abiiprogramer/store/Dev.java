package com.abiiprogramer.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Dev {

	public static void main(String[] args) {

//        Application context is the type of IOC container - which spring creates instances in that
        ApplicationContext context = SpringApplication.run(Dev.class, args);

        Laptop laptop = context.getBean(Laptop.class);
        laptop.playToLearn();

	}

}
