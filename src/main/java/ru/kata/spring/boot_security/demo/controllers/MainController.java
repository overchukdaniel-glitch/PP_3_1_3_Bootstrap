package ru.kata.spring.boot_security.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String showHomePage() {
        // Просто возвращаем пустую страницу, Spring Security покажет форму логина
        return "redirect:/login";
    }
}