package com.example.naitei.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.naitei.entity.TreasureChest;

public interface TreasureRepository extends JpaRepository<TreasureChest, Long> {
    Optional<TreasureChest> findByXAndY(int x, int y);
}
