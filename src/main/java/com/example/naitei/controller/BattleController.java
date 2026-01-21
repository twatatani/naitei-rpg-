package com.example.naitei.controller;


import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.naitei.config.dto.BattleDataDto;
import com.example.naitei.entity.Authentication;
import com.example.naitei.service.BattleService;

import lombok.RequiredArgsConstructor;


@Controller
@RequestMapping("/battle")
@RequiredArgsConstructor
public class BattleController {
	private final BattleService battleService;
	@GetMapping
	public String startBattle(@AuthenticationPrincipal Authentication auth,Model model) {
	    BattleDataDto battleData = battleService.getBattleData(auth.getUserId());
	    	    model.addAttribute("battleData", battleData);
	    return "battle";
	}

}