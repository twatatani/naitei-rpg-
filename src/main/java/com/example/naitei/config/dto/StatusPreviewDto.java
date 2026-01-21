package com.example.naitei.config.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StatusPreviewDto {
	// before (現在の装備込みステータス)
	private int beforeAtk;
    private int beforeDef;
    private int beforeHp;
    private int beforeMp;
    private int beforeSpd;
    private int beforeWis;
    private int beforeLuk;
    // after (新しい装備を付けた後のステータス)
    private int afterAtk;
    private int afterDef;
    private int afterHp;
    private int afterMp;
    private int afterSpd;
    private int afterWis;
    private int afterLuk;
 // diff (変化量)
    public int getAtkDiff() {return afterAtk-beforeAtk;}
    public int getDefDiff() {return afterDef-beforeDef;}
    public int getHpDiff() {return afterHp-beforeHp;}
    public int getMpDiff() {return afterMp-beforeMp;}
    public int getSpdDiff() {return afterSpd-beforeSpd;}
    public int getWisDiff() {return afterWis-beforeWis;}
    public int getLukDiff() {return afterLuk-beforeLuk;}
}
