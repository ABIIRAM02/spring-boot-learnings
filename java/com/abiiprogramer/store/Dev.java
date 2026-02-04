package com.abiiprogramer.store;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    @Autowired
//    @Qualifier("desktop") if comp doesn't have @Primary annotations
    private Player play;

    public void build(){
        play.playToLearn();
        System.out.println("Building Application");
    };

}
