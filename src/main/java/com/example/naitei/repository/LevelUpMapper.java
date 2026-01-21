package com.example.naitei.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Level;



@Mapper
public interface LevelUpMapper {
//レベルに対する上昇値参照
	Level findStatusByLevel(@Param("lvl") Integer lvl);
	
	 
}
