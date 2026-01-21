package com.example.naitei.config.dto;

import java.util.List;

import com.example.naitei.entity.ItemBox;
import com.example.naitei.entity.Magic;
import com.example.naitei.entity.Money;
import com.example.naitei.entity.Monster;
import com.example.naitei.entity.Player;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BattleDataDto {
	private List<Monster> monsters;
	private Player player;
	private Player playerStatus; 
	private List<Magic> magics;
	private Money money;
	private ItemBox itemBox;
}
