package com.example.naitei.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.PlayerItem;
import com.example.naitei.repository.PlayerItemMapper;
import com.example.naitei.service.PlayerItemService;

import lombok.RequiredArgsConstructor;
@Service
@Transactional
@RequiredArgsConstructor
public class PlayerItemServiceImpl implements PlayerItemService {
	private final PlayerItemMapper playerItemMapper;

	@Override
	public PlayerItem findItem(Integer playerId, Integer slotNo) {
		return playerItemMapper.getPlayerItemBySlot(playerId, slotNo);
	}

	@Override
	public boolean hasItemInSlot(Integer playerId, Integer slotNo) {
		PlayerItem playerItem =playerItemMapper.getPlayerItemBySlot(playerId, slotNo);
		return playerItem != null && playerItem.getItemId() != null;
		}

	@Override
	public void putIntoSlot(Integer playerId, Integer slotNo, Integer itemId) {
		playerItemMapper.updateSlot(playerId, slotNo, itemId);
	}

	@Override
	public void clearSlot(Integer playerId, Integer slotNo) {
		playerItemMapper.deleteSlot(playerId, slotNo);
	}

}
