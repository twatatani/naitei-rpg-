package com.example.naitei.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * お金
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Money {
	private Integer playerId;
	private Integer amount;
}
