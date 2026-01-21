package com.example.naitei.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Arm;
import com.example.naitei.entity.Player;

@Mapper
public interface PlayerMapper {

    Player selectPlayer(int id);

    List<Arm> selectEquippedArms(@Param("playerId") Integer playerId);


    List<Arm> findArmsByType(@Param("armType") String armType);

    Integer findEquippedArmId(
        @Param("playerId") Integer playerId,
        @Param("armType") String armType
    );
    
    void updateHpMp(@Param("playerId") Integer playerId, @Param("hp") Integer hp, @Param("mp") Integer mp);

    Integer countByName(@Param("name") String name);
    Integer countById(@Param("playerId") Integer playerId);

    void insertPlayer(Player player);
    
    void updatePlayer(Player player); 
}
