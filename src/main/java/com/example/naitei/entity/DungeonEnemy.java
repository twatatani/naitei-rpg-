package com.example.naitei.entity;

import java.util.Set;

public class DungeonEnemy {

    private int x;
    private int y;
    private String color;
    private int type;

    public DungeonEnemy(int x, int y, String color, int type) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.type = type;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public String getColor() { return color; }
    public int getType() { return type; }

    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

    /** 移動可能判定 */
    private boolean canMove(int tile) {
        return tile == 1 || tile == 2 || tile == 3 || tile == 4;
    }

    /**
     * プレイヤーに近づく（敵同士は重ならない）
     */
    public void moveTowardPlayer(int[][] layout, int px, int py, Set<String> occupied) {
        int cx = x;
        int cy = y;

        int dx = Integer.compare(px, cx);
        int dy = Integer.compare(py, cy);

        // 横方向優先
        if (dx != 0) {
            int nx = cx + dx;
            int ny = cy;
            String key = nx + "," + ny;

            if (nx >= 0 && nx < layout[0].length &&
                canMove(layout[ny][nx]) &&
                !occupied.contains(key)) {
                occupied.remove(cx + "," + cy);
                occupied.add(key);
                x = nx;
                return;
            }
        }

        // 縦方向
        if (dy != 0) {
            int nx = cx;
            int ny = cy + dy;
            String key = nx + "," + ny;

            if (ny >= 0 && ny < layout.length &&
                canMove(layout[ny][nx]) &&
                !occupied.contains(key)) {
                occupied.remove(cx + "," + cy);
                occupied.add(key);
                y = ny;
            }
        }
        // どちらも無理なら待機
    }
}
