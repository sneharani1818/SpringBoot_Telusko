package com.sneha.MyApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary //instead of this, we can use qualifier where autowired is used
public class Desktop implements Computer {
    public void compile(){
        System.out.println("Compiling on Desktop");
    }
}
