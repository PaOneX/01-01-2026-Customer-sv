package edu.icet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class customerController {

    @GetMapping("/name")
    public String getname(){
        return "Pawan";
    }
    @GetMapping("/age")
    public Integer getage(){
        return 30;
    }
    @GetMapping("/address")
    public String getAddress(){
        return "Colombo";
    }
    @GetMapping("/Country")
    public String getCountry(){
        return "Sri Lanka";
    }
}
