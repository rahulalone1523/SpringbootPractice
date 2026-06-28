package com.org.DeockerApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {

    @GetMapping("/welcome")
    public String getDetails(){
        return "Welcome to Java. Congrates !!!";
    }
}
