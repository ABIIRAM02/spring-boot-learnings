package com.abiiprogramer.store;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Player{

    @Override
    public void playToLearn(){
        System.out.println("Learning in big-screen");
    }
}
