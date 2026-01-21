package com.example.naitei.config.dto;

import java.util.List;

public class DungeonResponseDto {
	private int[][] map;
	private int playerX;
	private int playerY;
	private int offsetX;
	private int offsetY;
	private boolean floorChanged;
	private int currentFloor;
	private List<DungeonEnemyDto> enemies;
	private List<TreasureChestDto> chests;

	// ★ 追加
	private boolean canGoNextFloor;

	public DungeonResponseDto(
			int[][] map,
			int playerX,
			int playerY,
			int offsetX,
			int offsetY,
			boolean floorChanged,
			int currentFloor,
			List<DungeonEnemyDto> enemies,
			List<TreasureChestDto> chests,
			boolean canGoNextFloor) {
		this.map = map;
		this.playerX = playerX;
		this.playerY = playerY;
		this.offsetX = offsetX;
		this.offsetY = offsetY;
		this.floorChanged = floorChanged;
		this.currentFloor = currentFloor;
		this.enemies = enemies;
		this.chests = chests;
		this.canGoNextFloor = canGoNextFloor;
	}

	public int[][] getMap() {
		return map;
	}

	public int getPlayerX() {
		return playerX;
	}

	public int getPlayerY() {
		return playerY;
	}

	public int getOffsetX() {
		return offsetX;
	}

	public int getOffsetY() {
		return offsetY;
	}

	public boolean isFloorChanged() {
		return floorChanged;
	}

	public int getCurrentFloor() {
		return currentFloor;
	}

	public List<DungeonEnemyDto> getEnemies() {
		return enemies;
	}

	public List<TreasureChestDto> getChests() {
		return chests;
	}

	public boolean isCanGoNextFloor() {
		return canGoNextFloor;
	}
}
