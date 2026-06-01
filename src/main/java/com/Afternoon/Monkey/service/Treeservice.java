package com.Afternoon.Monkey.service;

import org.springframework.stereotype.Service;

@Service
public class Treeservice {

    public String greeting() {
        return "This is your greetings from Treeservice";
    }

    public String aboutme() {
        return "This is your about me from Treeservice";
    }

    public String messager() {
        return "This is your message from Treeservice";
    }
}
