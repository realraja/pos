package com.example.fitness_app_java.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public ResponseEntity<String> getHome(){
        return  ResponseEntity.ok("Api is Working properly!");
    }
}
