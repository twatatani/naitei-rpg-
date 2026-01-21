package com.example.naitei.service;

import com.example.naitei.config.dto.BattleDataDto;

public interface BattleService {
	BattleDataDto getBattleData(Integer playerId);
}
