package com.example.naitei.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Item;

@Mapper
public interface ItemMapper {
    List<Item> findAll();
    Item findById(Integer id);
    void insert(Item item);
    void update(Item item);
    void deleteById(Integer id);
    Item findByThingId(@Param("thingId") Integer thingId);
}

