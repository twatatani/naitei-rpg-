package com.example.naitei.service;

import com.example.naitei.config.dto.ShopResponseDto;

/**
 * shop:サービス
 */
public interface ShopService {
	/**
	 * プレイヤーが Thing を売る
	 * @throws Exception
	 */
	void sell(Integer playerId, Integer slotIndex)  throws Exception;
	/**
	 * プレイヤーが Thing を買う
	 * @throws Exception 
	 */
	void buy(Integer playerId,Integer thingId) throws Exception;
	/** 買い情報DTO */
	ShopResponseDto getBuyResponse(Integer playerId);
	ShopResponseDto getBuyResponse(Integer playerId,Integer thingId);
	/** 売り情報DTO */
	ShopResponseDto getSellResponse(Integer playerId);
	ShopResponseDto getSellResponse(Integer playerId,Integer slotIndex);
	
}
