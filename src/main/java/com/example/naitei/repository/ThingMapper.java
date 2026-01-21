package com.example.naitei.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.naitei.entity.Thing;

@Mapper
public interface ThingMapper {
	/** 商品(全部) */
    List<Thing> findAll();
    /** 商品(個別) */
    Thing findById(Integer id);
    /** 新商品追加 */
    void insert(Thing thing);
    /** 商品消去 */
    void deleteById(Integer id);
//    void update(Thing thing);
}

