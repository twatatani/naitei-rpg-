package com.example.naitei.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.config.dto.BattleDataDto;
import com.example.naitei.config.dto.PlayerItemDto;
import com.example.naitei.entity.ArmType;
import com.example.naitei.entity.Item;
import com.example.naitei.entity.ItemBox;
import com.example.naitei.entity.Magic;
import com.example.naitei.entity.Money;
import com.example.naitei.entity.Monster;
import com.example.naitei.entity.Player;
import com.example.naitei.repository.MagicMapper;
import com.example.naitei.repository.MoneyMapper;
import com.example.naitei.repository.MonsterMapper;
import com.example.naitei.service.BattleService;
import com.example.naitei.service.DungeonService;
import com.example.naitei.service.EquipService;
import com.example.naitei.service.ItemBoxService;
import com.example.naitei.service.PlayerService;

import lombok.RequiredArgsConstructor;
@Service
@Transactional
@RequiredArgsConstructor
public class BattleServiceImpl implements BattleService{
	private final MonsterMapper monsterMapper;
	private final MoneyMapper moneyMapper;
	private final MagicMapper magicMapper;
	private final ItemBoxService itemBoxService;
	private final PlayerService playerService;
	private final EquipService equipService;
	private final DungeonService dungeonService;
	
	@Override
	public BattleDataDto getBattleData(Integer playerId) {
	    Player player = playerService.getPlayerStatus(playerId);
	    
	    int floor = dungeonService.getCurrentFloor(); // ★ 今のフロア
        int encountId = floor;                         // ★ そのまま使う

	    // 装備を取得してセット
	    player.setWeapon(equipService.getEquippedArmByType(playerId, ArmType.WEAPON));
	    player.setArmor(equipService.getEquippedArmByType(playerId, ArmType.ARMOR));
	    player.setShield(equipService.getEquippedArmByType(playerId, ArmType.SHIELD));

	    // 装備込みで合計ステータスを計算
	    playerService.getPlayerStatus(playerId);

	    // モンスターや魔法、アイテムなども取得
	    List<Monster> monsters = monsterMapper.selectMonster(encountId);
	    List<Magic> magics = magicMapper.selectMagicByPlayerId(playerId);
	    Money money = moneyMapper.balanceInquiry(playerId);
	    ItemBox itemBox = itemBoxService.findAllByPlayerId(playerId);

	    return new BattleDataDto(monsters, player, player, magics, money, itemBox);
	}



	
	   public Map<String, Object> getPlayerItemsDto(Integer playerId) {
	        ItemBox box = itemBoxService.findAllByPlayerId(playerId);

	        List<PlayerItemDto> itemsDto = box.getItems().stream()
	            .map(pi -> {
	                if (pi.getItem() != null) {
	                    Item item = pi.getItem();
	                    PlayerItemDto dto = new PlayerItemDto();
	                    dto.setSlotNo(pi.getSlotNo());
	                    dto.setItemId(item.getItemId());
	                    dto.setName(item.getName());
	                    dto.setEffect(item.getEffect());
	                    dto.setValue(item.getValue());
	                    return dto;
	                } else {
	                    PlayerItemDto dto = new PlayerItemDto();
	                    dto.setSlotNo(pi.getSlotNo());
	                    return dto;
	                }
	            })
	            .toList();

	        Map<String, Object> response = new HashMap<>();
	        response.put("playerId", playerId);
	        response.put("items", itemsDto);
	        return response;
	    }

}
