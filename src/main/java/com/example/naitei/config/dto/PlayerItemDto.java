package com.example.naitei.config.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//PlayerItemDto などを作って slotNo も一緒に送る
public class PlayerItemDto {
 private Integer slotNo;
 private Integer itemId;
 private String name;
 private String effect;
 private Integer value;
}
