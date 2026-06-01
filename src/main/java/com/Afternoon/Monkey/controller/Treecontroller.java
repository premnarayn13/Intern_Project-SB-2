package com.Afternoon.Monkey.controller;

import com.Afternoon.Monkey.service.Treeservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Treecontroller {
    @Autowired
    Treeservice ts;

    @GetMapping("/")
    public String greet(){
        return ts.greeting();
    }

    @GetMapping("about")
    public String aboutus(){
        return ts.aboutme();
    }

    @GetMapping("messager")
    public String Message(){
        return ts.messager();
    }
}
