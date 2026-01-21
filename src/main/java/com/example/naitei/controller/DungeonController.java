package com.example.naitei.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.naitei.config.dto.DungeonResponseDto;
import com.example.naitei.config.dto.OpenChestResponseDto;
import com.example.naitei.service.DungeonService;
import com.example.naitei.service.TreasureService;

@Controller
public class DungeonController {

    private final DungeonService dungeonService;
    private final TreasureService treasureService;
 

    public DungeonController(DungeonService dungeonService, TreasureService treasureService) {
        this.dungeonService = dungeonService;
        this.treasureService = treasureService;
    }

    /* =========================
       ダンジョン画面表示
       ========================= */
    @GetMapping("/dungeon")
    public String dungeon() {
        dungeonService.ensureInitialized();
        return "dungeon"; // resources/templates/dungeon.html
    }

    /* =========================
       プレイヤー移動用JSON API
       ========================= */
    @GetMapping("/dungeon/moveJson")
    @ResponseBody
    public DungeonResponseDto moveJson(
            @RequestParam(defaultValue = "none") String dir,
            @RequestParam(defaultValue = "10") int rangeX,
            @RequestParam(defaultValue = "10") int rangeY) {

        dungeonService.ensureInitialized();
        if (!"none".equals(dir)) dungeonService.movePlayer(dir);

        boolean canGoNext = dungeonService.canMoveToNextFloor();

        int[][] visible = dungeonService.getVisibleMap(rangeX, rangeY);
        int minX = Math.max(0, dungeonService.getPlayerX() - rangeX);
        int minY = Math.max(0, dungeonService.getPlayerY() - rangeY);

        return new DungeonResponseDto(
                visible,
                dungeonService.getPlayerX() - minX,
                dungeonService.getPlayerY() - minY,
                minX,
                minY,
                false,
                dungeonService.getCurrentFloor(),
                dungeonService.getEnemiesDto(minX, minY),
                dungeonService.getChestsDto(dungeonService.getCurrentFloor(), minX, minY),
                canGoNext
        );
    }

    /* =========================
       階層移動確定API
       ========================= */
    @GetMapping("/dungeon/nextFloor")
    @ResponseBody
    public void nextFloor() {
        dungeonService.tryMoveToNextFloor();
    }

    /* =========================
       宝箱オープン
       ========================= */
    @GetMapping("/dungeon/openChest")
    @ResponseBody
    public OpenChestResponseDto openChest(@RequestParam int x,
                                          @RequestParam int y) {
        return treasureService.openChest(x, y);
    }

    /* =========================
       ★ 逃走用API：敵を再配置してダンジョンに戻る
       ========================= */
    @GetMapping("/dungeon/run")
    public String run() {
        dungeonService.randomizeEnemies(); // プレイヤー周囲に敵が出ない安全配置で再配置
        return "redirect:/dungeon";        // ダンジョン画面に戻す
    }
}
