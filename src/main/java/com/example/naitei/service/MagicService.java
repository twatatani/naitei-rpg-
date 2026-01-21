package com.example.naitei.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.Magic;
import com.example.naitei.repository.MagicMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class MagicService {
    private final MagicMapper magicMapper;

    // 全魔法
    public List<Magic> selectAllMagic() {
        List<Magic> magicList = magicMapper.selectAllMagic();
        System.out.println("取得した魔法リスト: " + magicList); // デバッグ用
        return magicList;
    }
    /**
     * プレイヤーのレベルに応じて習得可能な魔法（全魔法の中から）をピックアップする
     * @param playerLevel プレイヤーの現在のレベル
     * @return 習得可能な魔法リスト
     */
    public List<Magic> selectAvailableMagicByLevel(int playerLevel) {
        List<Magic> allMagic = magicMapper.selectAllMagic();
        List<Magic> availableMagic = allMagic.stream()
                .filter(magic -> magic.getSkillLevel() <= playerLevel)
                .toList();
        return availableMagic;
        }

    // ID で魔法取得
    public Magic selectMagic(int id) {
        return magicMapper.selectMagic(id);
    }

    //playermagicから自分の使える魔法を取り出す
    public List<Magic> selectMagicByPlayerId(int playerId) {
        List<Magic> magicList = magicMapper.selectMagicByPlayerId(playerId);
        System.out.println("プレイヤーID " + playerId + " の魔法リスト: " + magicList);
        return magicList;
    }
    
    /**
     * プレイヤーのレベルに応じて未習得の魔法を登録し、新しく習得した魔法のリストを返す
     * @return 今回新しく習得した魔法のリスト
     */
    public List<Magic> registerAvailableMagic(int playerId, int playerLevel) {
        List<Magic> availableMagic = selectAvailableMagicByLevel(playerLevel);
        List<Integer> currentMagicIds = magicMapper.selectMagicByPlayerId(playerId)
                .stream()
                .map(Magic::getId)
                .toList();
        List<Magic> newlyLearnedMagic = new ArrayList<>();
        
        for (Magic magic : availableMagic) {
            if (!currentMagicIds.contains(magic.getId())) {
                magicMapper.insertPlayerMagic(playerId, magic.getId());
                newlyLearnedMagic.add(magic);
            }
        }

        return newlyLearnedMagic; 
    }
    
    /**
     * playermagicの新規作成
     */
    public void createInitialPlayerMagic(int playerId) {
    	registerAvailableMagic(playerId, 1);
    }
    
    /**
     * 魔法が使用可能か（MPが足りているか）判定する
     * @param magicId 魔法ID
     * @param currentMp プレイヤーの現在MP
     * @return 使用可能ならtrue
     */
    public boolean canCastMagic(int magicId, int currentMp) {
        Magic magic = magicMapper.selectMagic(magicId);
        return magic != null && currentMp >= magic.getMpCost();
    }
}
