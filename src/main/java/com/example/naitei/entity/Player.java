package com.example.naitei.entity;

import lombok.Data;

@Data
public class Player {

    private Integer id;
    private String name;

    // 基礎ステ
    private Integer hp;
    private Integer mp;
    private Integer atk;
    private Integer def;
    private Integer wis;
    private Integer spd;
    private Integer luk;

    private Integer lvl;
    private Integer nextlvl;

    // 装備
    private Arm weapon;
    private Arm armor;
    private Arm shield;

    private Integer maxHp;
    private Integer maxMp;
    
//    private Integer Exp;
    // ===== 合計ステ（画面表示用） =====
    private Integer totalHp;
    private Integer totalMp;
    private Integer totalAtk;
    private Integer totalDef;
    private Integer totalWis;
    private Integer totalSpd;
    private Integer totalLuk;
}
