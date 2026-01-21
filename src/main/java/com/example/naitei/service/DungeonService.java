package com.example.naitei.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.naitei.config.dto.DungeonEnemyDto;
import com.example.naitei.config.dto.TreasureChestDto;
import com.example.naitei.entity.DungeonEnemy;
import com.example.naitei.entity.DungeonMap;
import com.example.naitei.entity.DungeonPlayer;
import com.example.naitei.entity.TreasureChest;
import com.example.naitei.repository.DungeonRepository;
import com.example.naitei.repository.TreasureRepository;

@Service
public class DungeonService {

    private final DungeonRepository dungeonRepo;
    private final TreasureRepository treasureRepo;
    private final BossFloorGenerator bossFloorGenerator;
    private final DungeonGenerator generator = new DungeonGenerator();

    private DungeonPlayer player;
    private final List<DungeonEnemy> enemies = new ArrayList<>();
    private int currentFloor = 1;
    private final Random rand = new Random();

    private static final int LAST_NORMAL_FLOOR = 3;
    private static final int BOSS_FLOOR = 4;

    public DungeonService(DungeonRepository dungeonRepo, 
                          TreasureRepository treasureRepo,
                          BossFloorGenerator bossFloorGenerator) {
        this.dungeonRepo = dungeonRepo;
        this.treasureRepo = treasureRepo;
        this.bossFloorGenerator = bossFloorGenerator;
    }

    public DungeonPlayer getPlayer() {
        return player;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public List<DungeonEnemy> getEnemies() {
        return enemies;
    }

    public int getPlayerX() {
        return player.getX();
    }

    public int getPlayerY() {
        return player.getY();
    }

    public void generateFixedDungeon() {
        generateFloor(currentFloor, 25, 5);
    }

    public void ensureInitialized() {
        if (player == null)
            generateFixedDungeon();
    }

    public List<DungeonEnemyDto> getEnemiesDto(int offsetX, int offsetY) {
        return enemies.stream()
                .map(e -> new DungeonEnemyDto(
                        e.getX() - offsetX,
                        e.getY() - offsetY,
                        e.getColor(),
                        e.getType() // ← ここでボスタイプ4を渡す
                ))
                .toList();
    }


    public List<TreasureChestDto> getChestsDto(int floor, int offsetX, int offsetY) {
        return treasureRepo.findAll().stream()
                .filter(c -> c.getFloor() == floor)
                .map(c -> new TreasureChestDto(c.getX() - offsetX, c.getY() - offsetY, c.isOpened()))
                .toList();
    }

    public boolean canMoveToNextFloor() {
        int[][] layout = getFullLayout(currentFloor);
        int px = player.getX();
        int py = player.getY();
        return layout[py][px] == 3 && player.isHasKey();
    }

    
    /** 通常フロア生成 */
    private void generateFloor(int floor, int roomCount, int treasureCount) {
        int size = 20;
        int[][] layout = generator.generate(size, roomCount);

        int entranceX = -1, entranceY = -1;
        outer: for (int y = 0; y < size; y++)
            for (int x = 0; x < size; x++)
                if (layout[y][x] == 2) {
                    entranceX = x;
                    entranceY = y;
                    break outer;
                }

        if (player == null)
            player = new DungeonPlayer(entranceX, entranceY);
        else {
            player.setX(entranceX);
            player.setY(entranceY);
        }

        // 敵生成
        enemies.clear();
        String[] colors = { "red", "blue", "green", "yellow" };
        for (int i = 0; i < 1; i++) { // 一旦敵数0
            int ex, ey;
            do {
                ex = rand.nextInt(size);
                ey = rand.nextInt(size);
            } while (layout[ey][ex] != 1 || (ex == entranceX && ey == entranceY));
            enemies.add(new DungeonEnemy(ex, ey, colors[rand.nextInt(colors.length)], i));
        }

        // 宝箱生成
        treasureRepo.deleteAll();
        int keyIndex = rand.nextInt(treasureCount);
        for (int i = 0; i < treasureCount; i++) {
            int tx, ty;
            do {
                tx = rand.nextInt(size);
                ty = rand.nextInt(size);
            } while (layout[ty][tx] != 1 || layout[ty][tx] == 3);
            TreasureChest chest = new TreasureChest();
            chest.setX(tx);
            chest.setY(ty);
            chest.setFloor(floor);
            chest.setOpened(false);
            chest.setHasKey(i == keyIndex);
            treasureRepo.save(chest);
            layout[ty][tx] = 4;
        }

        saveLayout(layout, floor);
    }

    public void randomizeEnemies() {
        if (enemies.isEmpty())
            return;
        int[][] layout = getFullLayout(currentFloor);
        int width = layout[0].length, height = layout.length;
        for (DungeonEnemy e : enemies) {
            int x, y;
            do {
                x = rand.nextInt(width);
                y = rand.nextInt(height);
            } while (layout[y][x] != 1);
            e.setX(x);
            e.setY(y);
        }
    }

    public void movePlayer(String dir) {
        int[][] layout = getFullLayout(currentFloor);
        player.move(dir, layout);
        moveEnemies();
    }

    private void moveEnemies() {
        int[][] layout = getFullLayout(currentFloor);
        int px = player.getX();
        int py = player.getY();

        Collections.shuffle(enemies, rand);

        Set<String> occupied = new HashSet<>();
        for (DungeonEnemy e : enemies) {
            occupied.add(e.getX() + "," + e.getY());
        }

        for (DungeonEnemy e : enemies) {
            if (e.getType() == 4) continue; // ボスは動かさない
            e.moveTowardPlayer(layout, px, py, occupied);
        }
    }

    /** 階層遷移 */
    public boolean tryMoveToNextFloor() {
        int[][] layout = getFullLayout(currentFloor);
        int px = player.getX(), py = player.getY();
        if (layout[py][px] != 3 || !player.isHasKey())
            return false;

        player.setHasKey(false);

        if (currentFloor < LAST_NORMAL_FLOOR) {
            currentFloor++;
            generateFloor(currentFloor, 25, 5);
        } else if (currentFloor == LAST_NORMAL_FLOOR) {
            currentFloor = BOSS_FLOOR;
            bossFloorGenerator.generateBossFloor(player, enemies, BOSS_FLOOR);
        } else {
            return false;
        }
        return true;
    }

    public int[][] getVisibleMap(int rangeX, int rangeY) {
        int[][] layout = getFullLayout(currentFloor);
        int px = player.getX(), py = player.getY();
        int minX = Math.max(0, px - rangeX), minY = Math.max(0, py - rangeY);
        int maxX = Math.min(layout[0].length - 1, px + rangeX);
        int maxY = Math.min(layout.length - 1, py + rangeY);
        int[][] visible = new int[maxY - minY + 1][maxX - minX + 1];
        for (int y = minY; y <= maxY; y++)
            for (int x = minX; x <= maxX; x++)
                visible[y - minY][x - minX] = layout[y][x];
        return visible;
    }

    private int[][] getFullLayout(int floor) {
        List<DungeonMap> tiles = dungeonRepo.findByFloor(floor);
        int width = tiles.stream().mapToInt(DungeonMap::getX).max().orElse(0) + 1;
        int height = tiles.stream().mapToInt(DungeonMap::getY).max().orElse(0) + 1;
        int[][] layout = new int[height][width];
        for (DungeonMap tile : tiles)
            layout[tile.getY()][tile.getX()] = tile.getType();
        return layout;
    }

    private void saveLayout(int[][] layout, int floor) {
        dungeonRepo.deleteAll();
        List<DungeonMap> tiles = new ArrayList<>();
        for (int y = 0; y < layout.length; y++)
            for (int x = 0; x < layout[y].length; x++) {
                DungeonMap tile = new DungeonMap();
                tile.setX(x);
                tile.setY(y);
                tile.setType(layout[y][x]);
                tile.setFloor(floor);
                tiles.add(tile);
            }
        dungeonRepo.saveAll(tiles);
    }
}
