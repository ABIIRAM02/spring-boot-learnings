package com.abiiprogramer.store;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    @Autowired // Field injection
    private Laptop lap;

    public void build(){
        lap.playToLearn();
        System.out.println("Building Application");
    };

}
