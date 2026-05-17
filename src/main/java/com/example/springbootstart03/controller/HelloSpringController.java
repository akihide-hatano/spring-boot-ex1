package com.example.springbootstart03.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloSpringController {
    @GetMapping("/hello")
    public String hello(){
        return "hello-spring";
    }
}
