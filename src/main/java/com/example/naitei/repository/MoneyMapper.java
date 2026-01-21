package com.example.naitei.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Money;

@Mapper
public interface MoneyMapper {
	
	/** 残高参照*/
	Money balanceInquiry(@Param("player_id") Integer playerId);
	/** 出金*/
	void withdraw(@Param("player_id") Integer playerId,@Param("price") Integer price);
	/** 入金*/
	void deposit(@Param("player_id") Integer playerId,@Param("price") Integer price);
	/** 新規作成 */
	void insertInitialMoney(@Param("player_id") Integer playerId);
	/** 削除 */
	void deleteByPlayerId(@Param("player_id") Integer playerId);
	/** 残高直接書込み */
	void updateAmount(@Param("player_id") Integer playerId,@Param("amount") Integer amount);
	/** 通帳照会 */
	boolean exists(@Param("player_id") Integer playerId);
}
