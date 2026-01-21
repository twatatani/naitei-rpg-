package com.example.naitei.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Arm;

@Mapper
public interface PlayerArmMapper {

	/** 装備品参照 */
	Arm findEquippedArm(@Param("playerId") Integer playerId,@Param("armType") String armType);
	/** 装備 */
	void equip(@Param("playerId") Integer playerId,@Param("armType") String armType,@Param("armId") Integer armId);
	/** 外す */
	void unequip(@Param("playerId") Integer playerId,@Param("armType") String armType);
	/** 装備欄作成 */
	void createArmSlot(@Param("playerId") Integer playerId,@Param("armType") String armType);
	/** 装備欄削除 */
	void deleteArmSlot(@Param("playerId") Integer playerId,@Param("armType") String armType);
	/** 新規作成 */
	void createInitialPlayerArms(@Param("playerId") Integer playerId);
	/** 全削除 */
	void deleteAllByPlayerId(@Param("playerId") Integer playerId);
}
