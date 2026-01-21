package com.example.naitei.entity;

import lombok.Data;

@Data
public class Magic {
    private Integer id;
    private String name;
    private String type;
    private Integer mpCost;      // ← 修正
    private String effect;
    private Integer skillLevel;  // ← 修正

    public Integer getMpCost() {
        return mpCost;
    }

    public void setMpCost(Integer mpCost) {
        this.mpCost = mpCost;
    }

    public Integer getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(Integer skillLevel) {
        this.skillLevel = skillLevel;
    }
}
