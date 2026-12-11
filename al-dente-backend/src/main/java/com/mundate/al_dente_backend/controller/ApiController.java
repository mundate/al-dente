package com.mundate.al_dente_backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    String hello() {
        return "Hello world!";
    }
}