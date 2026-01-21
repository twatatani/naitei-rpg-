package com.example.naitei.entity;

import lombok.Data;

@Data
public class PlayerArm {
	/** 勇者id */
	private Integer playerId;
	
	// 装備
    private Arm weapon;
    private Arm armor;
    private Arm shield;
}
