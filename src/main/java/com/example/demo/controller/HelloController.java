package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class HelloController {

    @GetMapping("/")
    public String home(Model model) {
        String formattedTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("MMMM d, yyyy h:mm:ss a"));
        model.addAttribute("serverTime", formattedTime);
        return "hello";
    }

    @PostMapping("/user")
    public String user(@RequestParam("name") String name, Model model) {
        model.addAttribute("name", name);
        return "user";
    }
}
