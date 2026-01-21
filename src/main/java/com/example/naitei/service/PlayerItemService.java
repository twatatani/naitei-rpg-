package com.example.naitei.service;

import com.example.naitei.entity.PlayerItem;

public interface PlayerItemService {
	/** 持物閲覧 */
	PlayerItem findItem(Integer playerId,Integer slotNo) ;
	/** スロットにアイテムが入っているかチェック */
	boolean hasItemInSlot(Integer playerId,Integer slotNo);
	/** スロットに直接アイテムを入れる */
	void putIntoSlot(Integer playerId,Integer slotNo,Integer itemId);
	/** スロットを空にする */
	void clearSlot(Integer playerId, Integer slotNo);
}
