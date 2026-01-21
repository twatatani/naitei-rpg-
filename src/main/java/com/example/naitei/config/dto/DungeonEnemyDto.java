package com.example.naitei.config.dto;

public class DungeonEnemyDto {
    private int x;
    private int y;
    private String color;
    private int type;

    public DungeonEnemyDto() {}

    // 3引数コンストラクター（旧コード対応）
    public DungeonEnemyDto(int x, int y, String color) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.type = 0;
    }

    // 4引数コンストラクター（ボス対応）
    public DungeonEnemyDto(int x, int y, String color, int type) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.type = type;
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getType() { return type; }
    public void setType(int type) { this.type = type; }
}
