package com.jairoreyes.mutlitier_web_app.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jairoreyes.mutlitier_web_app.entity.Greeting;
import com.jairoreyes.mutlitier_web_app.repository.GreetingRepository;

@RestController
public class HomeController {

    @Autowired
    private GreetingRepository repository;

    @GetMapping("/")
    public Greeting showHome(String name, Model model) {
        return repository.findById(1).orElse(new Greeting("Not Found 😕"));
    }

}
