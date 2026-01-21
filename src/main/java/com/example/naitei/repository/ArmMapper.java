package com.example.naitei.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Arm;

@Mapper
public interface ArmMapper {

    List<Arm> findAll();

    Arm findById(@Param("id") Integer id);

    void insert(Arm arm);

    void update(Arm arm);

    void deleteById(@Param("id") Integer id);
    
    Arm findByThingId(@Param("thingId") Integer thingId);
}
