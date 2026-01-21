package com.example.naitei.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.naitei.entity.ArmType;
import com.example.naitei.entity.Authentication;
import com.example.naitei.entity.ItemBox;
import com.example.naitei.entity.Magic;
import com.example.naitei.entity.Player;
import com.example.naitei.entity.PlayerItem;
import com.example.naitei.service.EquipService;
import com.example.naitei.service.ItemBoxService;
import com.example.naitei.service.MagicService;
import com.example.naitei.service.PlayerService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;
    private final EquipService equipService;
    private final MagicService magicService;     // MagicMapper → MagicService に変更
    private final ItemBoxService itemBoxService;
    /** ステータス画面 */
    @GetMapping("/status") 
    public String status(@AuthenticationPrincipal Authentication auth, Model model) {
    	Integer playerId = auth.getUserId();
    	// プレイヤー情報
    	Player player = playerService.getPlayerStatus(playerId);
    	// ★ ここで合計ステータス計算
//    	player.updateTotalStats();
    	System.out.println(player.getName());
    	model.addAttribute("player", player);



        // 装備リスト
        model.addAttribute("weaponList",
                equipService.getArmList(playerId, ArmType.WEAPON));
        model.addAttribute("armorList",
                equipService.getArmList(playerId, ArmType.ARMOR));
        model.addAttribute("shieldList",
                equipService.getArmList(playerId, ArmType.SHIELD));

        // 所持アイテム
        ItemBox inventory = itemBoxService.findAllByPlayerId(playerId);
 //       model.addAttribute("inventory", inventory);
     // 所持アイテム（最大5スロット）
        if (inventory == null) {
            inventory = new ItemBox();
            inventory.setItems(new ArrayList<>()); // 空リストをセット
        }

        List<PlayerItem> slots = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            final int slotNo = i;
            PlayerItem pi = inventory.getItems().stream()
                    .filter(item -> item.getSlotNo() == slotNo)
                    .findFirst()
                    .orElse(null);
            if (pi != null && pi.getItem() == null) { pi = null; }
            slots.add(pi);
        }
        model.addAttribute("inventorySlots", slots);
        model.addAttribute("inventory", inventory); // null回避のため追加

        
        
        
        // 魔法リスト（MagicService 経由）
        List<Magic> magics = magicService.selectMagicByPlayerId(playerId);
        model.addAttribute("magic_spells", magics);

        return "status"; 
    }
  
//    /** 装備する */
//    @PostMapping("/player/equip")
//    public String equip(
//            @RequestParam Integer playerId,
//            @RequestParam String armType,
//            @RequestParam Integer armId) {
//
//        equipService.equip(playerId, armType, armId);
//        return "redirect:/player/status/" + playerId;
//    }
//
//    /** 装備を外す */
//    @PostMapping("/player/unequip")
//    public String unequip(
//            @RequestParam Integer playerId,
//            @RequestParam String armType) {
//
//        equipService.unequip(playerId, armType);
//        return "redirect:/player/status/" + playerId;
//    }
//
//    /** アイテム使用 */
//    @PostMapping("/player/{playerId}/use-item")
//    public String useItem(
//            @PathVariable Integer playerId,
//            @RequestParam Integer itemId,
//            RedirectAttributes ra) {
//
//        // 例：ItemService 経由でアイテム使用
//        // itemService.useItem(playerId, itemId);
//
//        return "redirect:/player/status/" + playerId;
//    }
}
