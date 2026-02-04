package com.abiiprogramer.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MainFile {

	public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(MainFile.class, args);
        Dev dev = context.getBean(Dev.class);

        dev.build();
	}

}
