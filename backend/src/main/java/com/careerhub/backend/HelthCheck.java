package com.careerhub.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelthCheck {


    @GetMapping("/index")
    public String isServerRunning(){return "Server is Running ";}
}
