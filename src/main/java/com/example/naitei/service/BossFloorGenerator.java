package com.example.naitei.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.naitei.config.dto.DungeonEnemyDto;
import com.example.naitei.entity.DungeonEnemy;
import com.example.naitei.entity.DungeonMap;
import com.example.naitei.entity.DungeonPlayer;
import com.example.naitei.repository.DungeonRepository;

@Service
public class BossFloorGenerator {

    private final DungeonRepository dungeonRepo;

    public BossFloorGenerator(DungeonRepository dungeonRepo) {
        this.dungeonRepo = dungeonRepo;
    }

    /** ボス階生成 */
    public List<DungeonEnemyDto> generateBossFloor(
            DungeonPlayer player,
            List<DungeonEnemy> enemies,
            int bossFloor
    ) {
        int width = 21;
        int height = 15;

        int[][] layout = createBossRoomLayout(width, height);

        // プレイヤー初期位置（下側中央）
        int px = width / 2;
        int py = height - 3;
        player.setX(px);
        player.setY(py);

        // ボス生成（論理座標は中心1マス）
        int bx = width / 2;
        int by = 4;   // ← 上から4マス（3×3ボス用に余裕）


        enemies.clear();
        enemies.add(new DungeonEnemy(bx, by, "purple", 4));

        saveLayout(layout, bossFloor);

        return enemies.stream()
                .map(e -> new DungeonEnemyDto(
                        e.getX(), e.getY(), e.getColor(), e.getType()
                ))
                .collect(Collectors.toList());
    }

    /** ボス部屋専用レイアウト（自由に変更OK） */
    private int[][] createBossRoomLayout(int width, int height) {
        int[][] map = new int[height][width];

        // 全部壁
        for (int y = 0; y < height; y++)
            for (int x = 0; x < width; x++)
                map[y][x] = 0;

        // 四角形アリーナ
        for (int y = 3; y < height - 3; y++) {
            for (int x = 3; x < width - 3; x++) {
                map[y][x] = 1; // 床
            }
        }

        // 入口
        map[height - 3][width / 2] = 2;

        return map;
    }

    private void saveLayout(int[][] layout, int floor) {
        dungeonRepo.deleteAll();
        List<DungeonMap> tiles = new ArrayList<>();

        for (int y = 0; y < layout.length; y++) {
            for (int x = 0; x < layout[y].length; x++) {
                DungeonMap tile = new DungeonMap();
                tile.setX(x);
                tile.setY(y);
                tile.setType(layout[y][x]);
                tile.setFloor(floor);
                tiles.add(tile);
            }
        }
        dungeonRepo.saveAll(tiles);
    }
}
