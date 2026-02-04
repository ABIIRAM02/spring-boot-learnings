package com.abiiprogramer.store;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Laptop implements Player {

    @Override
    public void playToLearn(){
        System.out.println("Learning annotations");
    }
}
