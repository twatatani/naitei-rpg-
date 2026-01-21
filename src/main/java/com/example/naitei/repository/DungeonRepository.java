package com.example.naitei.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.naitei.entity.DungeonMap;

public interface DungeonRepository extends JpaRepository<DungeonMap, Long> {
    List<DungeonMap> findByFloor(int floor); // 階層単位で取得
}
