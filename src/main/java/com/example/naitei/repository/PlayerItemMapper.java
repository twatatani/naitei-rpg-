package com.example.naitei.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.PlayerItem;

@Mapper
public interface PlayerItemMapper {

	/** 全持物閲覧 */
	List<PlayerItem> findAllByPlayerId(@Param("player_id") Integer playerId);
	/** スロット閲覧(戻り値PlayerItem) */
	PlayerItem getPlayerItemBySlot(@Param("player_id") Integer playerId,@Param("slot_no") Integer slotNo) ;
	/** 持物上書き */
	void updateSlot(@Param("player_id") Integer playerId,@Param("slot_no") Integer slotNo,@Param("item_id") Integer itemId) ;
	/** 1スロット削除 */
	void deleteSlot( @Param("player_id") Integer playerId, @Param("slot_no") Integer slotNo );
	/** 新規作成 */
	void createInitialItemBox(@Param("player_id") Integer playerId);
	/** 全削除 */
	void deleteAllByPlayerId(@Param("player_id") Integer playerId);
}
