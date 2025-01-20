package com.hash.hajjtracking.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    @RequestMapping(path = "/ha")
    public String hello() {
        return "Hello World";
    }

}
