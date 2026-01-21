package com.example.naitei.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.entity.Money;
import com.example.naitei.exception.NotEnoughMoneyException;
import com.example.naitei.repository.MoneyMapper;
import com.example.naitei.service.MoneyService;

import lombok.RequiredArgsConstructor;
@Service
@Transactional
@RequiredArgsConstructor
public class MoneyServiceImpl implements MoneyService {
	private final MoneyMapper moneyMapper;
	@Override
	public Money balanceInquiry(Integer playerId) {
		return moneyMapper.balanceInquiry(playerId);
	}

	@Override
	public void withdraw(Integer playerId,Integer price) {
		if(!canWithdraw(playerId, price)) {
			throw new NotEnoughMoneyException();
		}
		moneyMapper.withdraw(playerId, price);
	}

	@Override
	public void deposit(Integer playerId,Integer price) {
		moneyMapper.deposit(playerId,price);
	}

	@Override
	public void insertInitialMoney(Integer playerId) {
		moneyMapper.insertInitialMoney(playerId);
	}

	@Override
	public void deleteByPlayerId(Integer playerId) {
		moneyMapper.deleteByPlayerId(playerId);
		
	}

	@Override
	public void updateAmount(Integer playerId, Integer amount) {
		moneyMapper.updateAmount(playerId, amount);	
	}

	@Override
	public boolean exists(Integer playerId) {
		return moneyMapper.exists(playerId);
	}

	@Override
	public boolean canWithdraw(Integer playerId, Integer price) {
		return getAmount(playerId)>=price;
	}

	@Override
	public Integer getAmount(Integer playerId) {
		return moneyMapper.balanceInquiry(playerId).getAmount();
	}

	@Override
	public void resetAmount(Integer playerId) {
		moneyMapper.updateAmount(playerId, 0);
		
	}
}
