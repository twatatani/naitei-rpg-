package com.example.naitei.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Item extends Thing {

    private Integer itemId;  // ← 重要
    private String effect;
    private Integer value;

    // getter / setter
}

