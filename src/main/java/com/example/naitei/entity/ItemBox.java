package com.example.naitei.entity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
/** playerの持物箱 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemBox {
	private Integer playerId;
	private List<PlayerItem> items;
}
