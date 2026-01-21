package com.example.naitei.service;

import com.example.naitei.entity.ItemBox;

public interface ItemBoxService {
	/** 全持物閲覧 */
	ItemBox findAllByPlayerId(Integer playerId);
	/** 持物入手 */
	void putIntoItemBox(Integer playerId,Integer itemId) ;
	/** 持物放出 */
	void releaseItem(Integer playerId, Integer slotNo );
	/** 空きスロット検索 */
	Integer findEmptySlot(Integer playerId);
	/** アイテムボックス満杯チェック */
	boolean isItemBoxFull(Integer playerId);
	/** 新規作成 */
	void createInitialItemBox(Integer playerId);
	/** 全削除 */
	void deleteAllByPlayerId(Integer playerId);
}
