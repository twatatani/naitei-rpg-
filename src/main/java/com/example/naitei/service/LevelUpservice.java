package com.example.naitei.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.Level;
import com.example.naitei.entity.Player;
import com.example.naitei.repository.LevelUpMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class LevelUpservice{

    private final PlayerService playerService;
    private final LevelUpMapper levelUpMapper;
    private final MagicService magicService;

    public void levelUp(Player player) {

        int nextLevel = player.getLvl() + 1;
        Level levelData = levelUpMapper.findStatusByLevel(nextLevel);

        player.setLvl(nextLevel);
        player.setNextlvl(levelData.getNextlvl());

        player.setMaxHp(player.getMaxHp() + levelData.getHpIncrease());
        player.setMaxMp(player.getMaxMp() + levelData.getMpIncrease());
        player.setAtk(player.getAtk() + levelData.getAtkIncrease());
        player.setDef(player.getDef() + levelData.getDefIncrease());
        player.setSpd(player.getSpd() + levelData.getSpdIncrease());
        player.setWis(player.getWis() + levelData.getWisIncrease());
        player.setLuk(player.getLuk() + levelData.getLukIncrease());
        player.setHp(player.getMaxHp());
        player.setMp(player.getMaxMp());
        magicService.registerAvailableMagic(player.getId(), nextLevel);
    }

    
    public void levelUpByExp(Integer playerId, Integer gainedExp) {

        Player player = playerService.getPlayerStatus(playerId);

 //       player.setExp(player.getExp() + gainedExp);
        player.setNextlvl(player.getNextlvl() - gainedExp);

        while (player.getNextlvl() <= 0) {

            int carryOverExp = -player.getNextlvl();

            // 永続化しない levelUp
            levelUp(player);

            // 余剰経験値を次へ
            player.setNextlvl(player.getNextlvl() - carryOverExp);
        }

        playerService.updatePlayer(player);
    }

}
