package com.example.naitei.service;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.naitei.config.dto.OpenChestResponseDto;
import com.example.naitei.entity.TreasureChest;
import com.example.naitei.repository.TreasureRepository;

@Service
public class TreasureService {

    private final TreasureRepository treasureRepo;
    private final DungeonService dungeonService;
    private final MoneyService moneyService;

    public TreasureService(TreasureRepository treasureRepo,
                           DungeonService dungeonService,
                           MoneyService moneyService) {
        this.treasureRepo = treasureRepo;
        this.dungeonService = dungeonService;
        this.moneyService = moneyService;
    }

    public OpenChestResponseDto openChest(int x, int y) {
        int px = dungeonService.getPlayerX();
        int py = dungeonService.getPlayerY();

        // プレイヤーが宝箱の近くにいるかチェック
        if (!((px == x && py == y) || (Math.abs(px - x) + Math.abs(py - y) == 1))) {
            return new OpenChestResponseDto(false, false, "宝箱の近くに立ってください");
        }

        TreasureChest chest = treasureRepo.findByXAndY(x, y).orElse(null);
        if (chest == null) {
            return new OpenChestResponseDto(false, false, "宝箱がありません");
        }

        if (chest.isOpened()) {
            return new OpenChestResponseDto(false, false, "もう開いてあります");
        }

        // 宝箱を開く
        chest.setOpened(true);
        treasureRepo.save(chest);

        if (chest.isHasKey()) {
            dungeonService.getPlayer().setHasKey(true);
            return new OpenChestResponseDto(true, true, "🔑 鍵を手に入れた！");
        }

        // ゴールドを取得
        int gold = new Random().nextInt(10) + 5;
        int playerId = dungeonService.getPlayer().getId();
        moneyService.deposit(playerId, gold);

        return new OpenChestResponseDto(true, false, gold + " ゴールドを手に入れた！");
    }
}
