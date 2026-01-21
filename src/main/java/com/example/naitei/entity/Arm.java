package com.example.naitei.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Arm extends Thing {

    private Integer armId;   
    private ArmType armType;

    private int atk;
    private int def;
    private int hp;
    private int mp;
    private int spd;
    private int wis;
    private int luk;
}
