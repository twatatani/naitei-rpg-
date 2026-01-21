package com.example.naitei.entity;

import lombok.Data;

@Data
public class PlayerItem {
	/** 勇者id */
	private Integer id;
	/** スロット番号 */
	private Integer slotNo;
	/** アイテムid */
	private Integer itemId;
	
	private Item item;	
}
