package com.example.naitei.entity;

public class DungeonPlayer {
	private int x;
	private int y;
	private boolean hasKey; // 鍵保持フラグ

	public DungeonPlayer(int x, int y) {
		this.x = x;
		this.y = y;
		this.hasKey = false;
	}

	public void move(String dir, int[][] layout) {
		int nx = x;
		int ny = y;

		switch (dir) {
		case "up" -> ny--;
		case "down" -> ny++;
		case "left" -> nx--;
		case "right" -> nx++;
		}

		if (ny < 0 || nx < 0 || ny >= layout.length || nx >= layout[0].length)
			return;

		int tile = layout[ny][nx];
		if (tile == 1 || tile == 2 || tile == 3 || tile == 4) {
			x = nx;
			y = ny;
		}
	}

	// ===== getter / setter =====
	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public boolean isHasKey() {
		return hasKey;
	}

	public void setHasKey(boolean hasKey) {
		this.hasKey = hasKey;
	}

	public int getId() {
		return 0;
	}
}
