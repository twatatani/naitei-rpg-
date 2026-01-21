package com.example.naitei.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Monster;


@Mapper
public interface MonsterMapper {
	List<Monster> selectMonster(@Param("mapid") Integer mapId);
}