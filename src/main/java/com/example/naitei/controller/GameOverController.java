package com.example.naitei.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping
public class GameOverController {
	
	@GetMapping("/gameover")
	public String showGameOver(@RequestParam(defaultValue = "false") boolean lastBoss) {
		if(lastBoss) {
			return "gameover-lastboss";
		}else {
			return "gameover";
			
		}
	}
}
