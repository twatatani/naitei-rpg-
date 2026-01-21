package com.example.naitei.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class EndingController {

    @GetMapping("/ending")
    public String ending() {
        return "ending";  // ending.html を返す
    }
   

}
