package com.example.DFProjecto;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class Projectocontroller {

    @GetMapping("/mw")
    public String Alo() {
        return "alo????";
    }
    
}
