package com.example.demo.controller;

import com.example.demo.model.HelloMessage;
import com.example.demo.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class HelloController {

    @Autowired
    private HelloService helloService;

    @GetMapping("/")
    public String home(Model model) {
        String formattedTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("MMMM d, yyyy h:mm:ss a"));
        model.addAttribute("serverTime", formattedTime);
        
        List<HelloMessage> messages = helloService.getAllMessages();
        model.addAttribute("messages", messages);
        
        return "hello";
    }

    @PostMapping("/user")
    public String user(@RequestParam("name") String name, Model model) {
        model.addAttribute("name", name);
        return "user";
    }

    @GetMapping("/messages")
    public String viewMessages(Model model) {
        List<HelloMessage> messages = helloService.getAllMessages();
        model.addAttribute("messages", messages);
        return "messages";
    }

    @PostMapping("/messages/save")
    public String saveMessage(@RequestParam("title") String title,
                             @RequestParam("content") String content) {
        HelloMessage message = new HelloMessage(title, content);
        helloService.saveMessage(message);
        return "redirect:/messages";
    }

    @GetMapping("/messages/delete/{id}")
    public String deleteMessage(@PathVariable Long id) {
        helloService.deleteMessage(id);
        return "redirect:/messages";
    }

    @GetMapping("/messages/search")
    public String searchMessages(@RequestParam("keyword") String keyword, Model model) {
        List<HelloMessage> messages = helloService.searchByTitle(keyword);
        model.addAttribute("messages", messages);
        return "messages";
    }
}