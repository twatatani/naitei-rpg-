package com.example.naitei.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.naitei.entity.Authentication;
import com.example.naitei.entity.Money;
import com.example.naitei.entity.Player;
import com.example.naitei.service.MoneyService;
import com.example.naitei.service.PlayerService;
import com.example.naitei.service.ShopService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/shop")
public class ShopController {
	private final ShopService shopService;
	private final PlayerService playerService;
	private final MoneyService moneyService;

	@GetMapping
	public String showShop(@AuthenticationPrincipal Authentication auth, Model model) {
		Integer heroId = auth.getUserId();
		Player hero = playerService.getPlayerStatus(heroId);
		Money money = moneyService.balanceInquiry(heroId);
		model.addAttribute("hero", hero);
		model.addAttribute("money", money);
		return "shop";
	}

	@GetMapping("/buy")
	public String buyShop(@AuthenticationPrincipal Authentication auth, Model model) {
		model.addAttribute("response", shopService.getBuyResponse(auth.getUserId()));
		return "buysell";
	}

	@GetMapping("/sell")
	public String sellShop(@AuthenticationPrincipal Authentication auth, Model model) {
		model.addAttribute("response", shopService.getSellResponse(auth.getUserId()));
		return "buysell";
	}
	
	@GetMapping("/buything")
	public String buyThing(@RequestParam("thingid") int thingId, @AuthenticationPrincipal Authentication auth, Model model) {
		model.addAttribute("response", shopService.getBuyResponse(auth.getUserId(),thingId));
		return "buything";
	}

	@GetMapping("/sellthing")
	public String sellThing(@RequestParam("slotIndex") int slotIndex, @AuthenticationPrincipal Authentication auth, Model model) {
		model.addAttribute("response", shopService.getSellResponse(auth.getUserId(), slotIndex));
		return "sellthing";
	}

	@GetMapping("/dealisdonebuy")
	public String dealIsDoneBuy(@RequestParam("thingid") int thingId, @AuthenticationPrincipal Authentication auth,
			RedirectAttributes redirectAttributes) {
		try {
			shopService.buy(auth.getUserId(), thingId);
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", e.getMessage());
			return "redirect:/shop/buything?thingid=" + thingId;
		}
		redirectAttributes.addFlashAttribute("afterDeal", true);
		return "redirect:/shop";
	}

	@GetMapping("/dealisdonesell")
	public String dealIsDoneSell(@RequestParam("slotIndex") int slotIndex, @AuthenticationPrincipal Authentication auth,
			RedirectAttributes redirectAttributes) {
		try {
			shopService.sell(auth.getUserId(), slotIndex);
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", e.getMessage());
			return "redirect:/shop/sellthing?slotIndex=" + slotIndex;
		}
		redirectAttributes.addFlashAttribute("afterDeal", true);
		return "redirect:/shop";
	}
}
