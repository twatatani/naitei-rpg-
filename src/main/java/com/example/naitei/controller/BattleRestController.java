package com.example.naitei.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.naitei.entity.ItemBox;
import com.example.naitei.entity.Player;
import com.example.naitei.entity.PlayerItem;
import com.example.naitei.service.ItemBoxService;
import com.example.naitei.service.LevelUpservice;
import com.example.naitei.service.MoneyService;
import com.example.naitei.service.PlayerItemService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class BattleRestController {

	private final PlayerItemService playerItemService;
	private final ItemBoxService itemBoxService;
	private final MoneyService moneyService;
	private final LevelUpservice levelUpService;

	// ===========================
	// プレイヤー情報更新
	// ===========================
	@PostMapping("/battle/updatePlayer")
	public ResponseEntity<String> updatePlayer(@RequestBody Player player) {
		try {
			System.out.println("受け取ったPlayer: " + player);
			// playerMapperは残す場合はここで呼べます
			return ResponseEntity.ok("プレイヤー情報更新成功");
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body("プレイヤー情報更新失敗: " + e.getMessage());
		}
	}

	// ===========================
	// ゴールド更新
	// ===========================
	@PostMapping("/player/updateAmount")
	public ResponseEntity<String> updateAmount(@RequestBody Map<String, Integer> payload) {
		Integer playerId = payload.get("playerId");
		Integer amount = payload.get("amount");

		if (playerId == null || amount == null) {
			return ResponseEntity.badRequest().body("playerId または amount がありません");
		}

		try {
			moneyService.updateAmount(playerId, amount);
			return ResponseEntity.ok("ゴールド更新成功");
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body("ゴールド更新失敗: " + e.getMessage());
		}
	}

	// ===========================
	// アイテム取得
	// ===========================
	@PostMapping("/battle/updatePlayerItem")
	public ResponseEntity<String> updatePlayerItem(@RequestBody Map<String, Object> payload) {
	    try {
	        Integer playerId = payload.get("player_id") instanceof Number ? ((Number)payload.get("player_id")).intValue() : null;
	        Integer itemId = payload.get("item_id") instanceof Number ? ((Number)payload.get("item_id")).intValue() : null;

	        if (playerId == null || itemId == null) {
	            return ResponseEntity.badRequest().body("playerId または itemId がありません");
	        }

	        if (itemBoxService.isItemBoxFull(playerId)) {
	            return ResponseEntity.badRequest().body("持ち物がいっぱいです");
	        }

	        itemBoxService.putIntoItemBox(playerId, itemId);
	        return ResponseEntity.ok("アイテム取得成功");

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(500).body("アイテム更新失敗: " + e.getMessage());
	    }
	}


	// ===========================
	// アイテム使用
	// ===========================
	@PostMapping("/battle/usePlayerItem")
	public ResponseEntity<String> usePlayerItem(@RequestBody Map<String, Integer> payload) {
		Integer playerId = payload.get("player_id");
		Integer slotNo = payload.get("slot_no");

		if (playerId == null || slotNo == null) {
			return ResponseEntity.badRequest().body("player_id または slot_no がありません");
		}

		try {
			if (!playerItemService.hasItemInSlot(playerId, slotNo)) {
				return ResponseEntity.badRequest().body("指定スロットのアイテムがありません");
			}

			// 使用前にアイテムを取得しておく
			PlayerItem playerItem = playerItemService.findItem(playerId, slotNo);

			String itemName = playerItem.getItemId() != null ? playerItem.getItem().getName() : "なし";
			String itemEffect = playerItem.getItemId() != null ? playerItem.getItem().getEffect() : "なし";
			Integer itemValue = playerItem.getItemId() != null ? playerItem.getItem().getValue() : 0;

			System.out.println("使用アイテム情報: slotNo=" + slotNo + ", name=" + itemName + ", effect=" + itemEffect
					+ ", value=" + itemValue);

			// アイテム使用（スロットクリア）
			playerItemService.clearSlot(playerId, slotNo);

			return ResponseEntity.ok("アイテムを使用しました");
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body("アイテム使用失敗: " + e.getMessage());
		}
	}

	// ===========================
	// プレイヤーの持ち物一覧取得
	// ===========================
	@PostMapping("/battle/getPlayerItems")
	public ResponseEntity<Map<String, Object>> getPlayerItems(@RequestBody Map<String, Integer> payload) {
		Integer playerId = payload.get("player_id");
		if (playerId == null)
			return ResponseEntity.badRequest().build();

		try {
			ItemBox items = itemBoxService.findAllByPlayerId(playerId);

			Map<String, Object> response = new HashMap<>();
			response.put("player_id", playerId);
			response.put("items", items.getItems());
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).build();
		}
	}

	// ===========================
	// 経験値取得
	// ===========================
	@PostMapping("/battle/getExp")
	public ResponseEntity<Map<String, Object>> getExp(
	        @RequestBody Map<String, Integer> payload) {

	    Integer playerId = payload.get("player_id");
	    Integer gainedExp = payload.get("exp");

	    System.out.println("playerId = " + playerId);
	    System.out.println("gainedExp = " + gainedExp);


	    if (playerId == null || gainedExp == null) {
	        return ResponseEntity.badRequest().build();
	    }

	    try {
	        // 経験値加算＆レベルアップ処理
	    	levelUpService.levelUpByExp(playerId, gainedExp);
	        Map<String, Object> response = new HashMap<>();
	        response.put("player_id", playerId);
	        response.put("gained_exp", gainedExp);

	        return ResponseEntity.ok(response);

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(500).build();
	    }
	}
}
