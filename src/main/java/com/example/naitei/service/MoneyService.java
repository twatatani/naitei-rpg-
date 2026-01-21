package com.example.naitei.service;

import com.example.naitei.entity.Money;

/**
 * Money:サービス
 */
public interface MoneyService {
	/** 残高参照 */
	Money balanceInquiry(Integer playerId);
	/** 出金 */
	void withdraw(Integer playerId,Integer price);
	/** 入金 */
	void deposit(Integer playerId,Integer price);
	/** 新規作成 */
	void insertInitialMoney(Integer playerId);
	/** 削除 */
	void deleteByPlayerId(Integer playerId);
	/** 残高直接書込み */
	void updateAmount(Integer playerId,Integer amount);
	/** 通帳照会 */
	boolean exists(Integer playerId);
	/** 残高チェック */
	boolean canWithdraw(Integer playerId,Integer price);
	/** 残高amount参照 */
	Integer getAmount(Integer playerId);
	/** 残高リセット */
	void resetAmount(Integer playerId);
}
