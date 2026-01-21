package com.example.naitei.entity;

import lombok.Data;

@Data
public class Thing {
	/** アイテムID */
    private Integer id;
    /** アイテム名 */
    private String name;
    /** 説明 */
    private String description;
    /** 値段 */
    private Integer price;
    /** レア度 */
    private String rarity;
    /** クラス名を呼び出すメソッド */
    public String getClassName() {
        return this.getClass().getSimpleName();
    }
    
// ここから下はうまくいけば相談
    private Integer itemId;  // ← 重要
    private String effect;
    private Integer value;
    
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
