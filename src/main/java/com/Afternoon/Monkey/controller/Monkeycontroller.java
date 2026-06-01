package com.Afternoon.Monkey.controller;

import com.Afternoon.Monkey.service.Monkeyservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Monkeycontroller {

    @Autowired
    Monkeyservice ms;

    @PostMapping("/postworld")
    public String saver() {
        return ms.getMonkey();
    }
}
