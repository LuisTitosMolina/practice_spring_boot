package com.luis.springboot.demo.aplicacionDemo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    // expose "/" that return "Viva er Betis manque pierda"

    @GetMapping("/")
    public String betis() {
        return "Viva er Betis manque pierda.";
    }
}
