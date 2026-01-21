package com.example.naitei.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.Arm;
import com.example.naitei.entity.Level;
import com.example.naitei.entity.Player;
import com.example.naitei.repository.LevelUpMapper;
import com.example.naitei.repository.PlayerArmMapper;
import com.example.naitei.repository.PlayerMapper;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerMapper playerMapper;
    private final LevelUpMapper levelUpMapper;
    private final ItemBoxService itemBoxService;
    private final MoneyService moneyService;
    private final PlayerArmMapper playerArmMapper;
    private final MagicService magicService;
    

    public Player getPlayerStatus(Integer playerId) {

        Player player = playerMapper.selectPlayer(playerId);
        if (player == null) {
            throw new IllegalArgumentException("player not found: id=" + playerId);
        }
        List<Arm> equippedArms = playerMapper.selectEquippedArms(playerId);
        // 装備初期化
        player.setWeapon(null);
        player.setArmor(null);
        player.setShield(null);

        if (equippedArms != null) {
            for (Arm arm : equippedArms) {
                if (arm == null || arm.getArmType() == null) continue;

                switch (arm.getArmType()) {
                    case WEAPON -> player.setWeapon(arm);
                    case ARMOR  -> player.setArmor(arm);
                    case SHIELD -> player.setShield(arm);
                }
            }
        }

        // ===== 合計ステ計算 =====
        player.setTotalAtk(
            safe(player.getAtk())
            + (player.getWeapon() != null ? safe(player.getWeapon().getAtk()) : 0)
        );

        player.setTotalDef(
            safe(player.getDef())
            + (player.getArmor() != null ? safe(player.getArmor().getDef()) : 0)
            + (player.getShield() != null ? safe(player.getShield().getDef()) : 0)
        );

        player.setTotalHp(
            safe(player.getHp())
            + (player.getWeapon() != null ? safe(player.getWeapon().getHp()) : 0)
        );

        player.setTotalMp(
            safe(player.getMp())
            + (player.getWeapon() != null ? safe(player.getWeapon().getMp()) : 0)
        );

        player.setTotalWis(
            safe(player.getWis())
            + (player.getWeapon() != null ? safe(player.getWeapon().getWis()) : 0)
        );

        player.setTotalSpd(
            safe(player.getSpd())
            + (player.getWeapon() != null ? safe(player.getWeapon().getSpd()) : 0)
        );

        player.setTotalLuk(
            safe(player.getLuk())
            + (player.getWeapon() != null ? safe(player.getWeapon().getLuk()) : 0)
        );
        return player;
    }
    private int safe(Integer v) {
        return v == null ? 0 : v;
    }
    /** プレイヤー存在チェック */
    public boolean existsByName(String name) {
        return playerMapper.countByName(name) > 0;
    }
    public boolean existsById(Integer id) {
        return playerMapper.countById(id) > 0;
    }
    
    /** 初期プレイヤー作成 */
    public void createInitialPlayer(Integer userId,String name) {

        Player player = new Player();
        Level levelData = levelUpMapper.findStatusByLevel(1);
        player.setId(userId);
        player.setName(name);
        player.setHp(levelData.getHpIncrease());
        player.setMp(levelData.getMpIncrease());
        player.setAtk(levelData.getAtkIncrease());
        player.setDef(levelData.getDefIncrease());
        player.setSpd(levelData.getSpdIncrease());
        player.setWis(levelData.getWisIncrease());
        player.setLuk(levelData.getLukIncrease());
        player.setLvl(1);
        player.setNextlvl(levelData.getNextlvl());
        player.setMaxHp(levelData.getHpIncrease());
        player.setMaxMp(levelData.getMpIncrease());
        playerMapper.insertPlayer(player);
        itemBoxService.createInitialItemBox(userId);
        moneyService.insertInitialMoney(userId);
        playerArmMapper.createInitialPlayerArms(userId);
        magicService.createInitialPlayerMagic(userId);
    }
    /** プレイヤー情報更新 */
    public void updatePlayer(Player player) {
        playerMapper.updatePlayer(player);
    }
}