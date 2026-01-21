package com.example.naitei.config.dto;
public class TreasureChestDto {
    private int x;
    private int y;
    private boolean opened;

    public TreasureChestDto() {}
    public TreasureChestDto(int x, int y, boolean opened) {
        this.x = x;
        this.y = y;
        this.opened = opened;
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public boolean isOpened() { return opened; }
    public void setOpened(boolean opened) { this.opened = opened; }
}
