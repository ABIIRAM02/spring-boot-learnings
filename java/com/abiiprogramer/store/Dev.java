package com.abiiprogramer.store;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    private Laptop lap;

    public Dev(Laptop laptop){
        this.lap = laptop;
    }

    public void build(){
        lap.playToLearn();
        System.out.println("Building Application");
    };

}
