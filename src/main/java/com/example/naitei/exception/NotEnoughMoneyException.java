package com.example.naitei.exception;

/**
 * 残金が足りない場合に発生する例外
 */

public class NotEnoughMoneyException extends RuntimeException {
	public NotEnoughMoneyException(String msg) {
		super(msg);
	}
	public NotEnoughMoneyException() {
		super("残金が足りません");
	}
}
