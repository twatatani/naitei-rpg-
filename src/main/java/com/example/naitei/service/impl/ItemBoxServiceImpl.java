package com.example.naitei.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.ItemBox;
import com.example.naitei.exception.NotAllowedItemException;
import com.example.naitei.repository.PlayerItemMapper;
import com.example.naitei.service.ItemBoxService;
import com.example.naitei.service.PlayerItemService;

import lombok.RequiredArgsConstructor;
@Service
@Transactional
@RequiredArgsConstructor
public class ItemBoxServiceImpl implements ItemBoxService {
	private final PlayerItemMapper playerItemMapper;
	private final PlayerItemService playerItemService;
	
	@Override
	public ItemBox findAllByPlayerId(Integer playerId) {	
		return new ItemBox(playerId,
				playerItemMapper.findAllByPlayerId(playerId));
	}

	@Override
	public void putIntoItemBox(Integer playerId, Integer itemId) {
		Integer emptySlot = findEmptySlot(playerId); 
		if (emptySlot == null) { 
			throw new NotAllowedItemException("アイテムボックスが満杯です。"); 
		} 
		playerItemService.putIntoSlot(playerId, emptySlot, itemId);
	}

	@Override
	public void releaseItem(Integer playerId, Integer slotNo) {
		playerItemService.clearSlot(playerId, slotNo);
	}

	@Override
	public Integer findEmptySlot(Integer playerId) {
		for(int i = 1; i <= 5 ; i++) {
			if(!playerItemService.hasItemInSlot(playerId, i)) {
				return i;
			}
		}
		return null;
	}

	@Override
	public boolean isItemBoxFull(Integer playerId) {
		for(int i = 1; i <= 5 ; i++) {
			if(!playerItemService.hasItemInSlot(playerId, i)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public void createInitialItemBox(Integer playerId) {
		playerItemMapper.createInitialItemBox(playerId);
	}
	
	@Override
	public void deleteAllByPlayerId(Integer playerId) {
		playerItemMapper.deleteAllByPlayerId(playerId);
	}

}
