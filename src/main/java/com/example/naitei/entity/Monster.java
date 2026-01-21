package com.example.naitei.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * することエンティティ
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Monster {
	private String monstername;
	private Integer hp;
	private Integer mp;
	private Integer atk;
	private Integer def;
	private Integer wiz;
	private Integer spd;
	private Integer luk;
	private Integer encountid;
	private Integer id;
	private Integer money;
	private Item item;
	private Integer exp;
	private String image;
	private boolean isLassBoss;
}