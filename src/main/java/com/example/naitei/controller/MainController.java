package com.example.naitei.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.naitei.entity.Authentication;
import com.example.naitei.service.LoginUserDatailsServiceImpl;
import com.example.naitei.service.PlayerService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MainController {

	private final LoginUserDatailsServiceImpl loginService;
	private final PlayerService playerService;

	@GetMapping("/")
	public String showMainScreen(@AuthenticationPrincipal Authentication auth) {

		if (auth.isFirstLoginFlag()) {
			Integer id = auth.getUserId();
			String playerName = auth.getDisplayname();

			if (!playerService.existsById(id)) {
				playerService.createInitialPlayer(id,playerName);
			}

			loginService.updateFlag(auth.getUserId(), false);
			auth.setFirstLoginFlag(false);
			return "redirect:/opening";
		}
		return "main";
	}
	
	@GetMapping("/main") 
	public String showMain() { return "main"; }
}
