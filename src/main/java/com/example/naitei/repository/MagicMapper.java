package com.example.naitei.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Magic;

@Mapper
public interface MagicMapper {
    /**
     * 全魔法取得
     * @return List<Magic>
     */
    List<Magic> selectAllMagic();
    /**
     * IDで魔法取得
     * @param id
     * @return Magic
     */
    Magic selectMagic(Integer id);
    
    /**
     * プレイヤーIDで魔法取得
     * @param playerId
     * @return
     */
    List<Magic> selectMagicByPlayerId(@Param("playerId") Integer playerId);
    
    /**
     * PlayerMagic挿入
     */
    void insertPlayerMagic(@Param("playerId") Integer playerId, @Param("magicId") Integer magicId);
    /**
     * PlayerMagic削除
     */
    void deleteAllPlayerMagic(@Param("playerId") Integer playerId);
    void deleteSpecificPlayerMagic(@Param("playerId") Integer playerId,@Param("magicId") Integer magicId);
}
