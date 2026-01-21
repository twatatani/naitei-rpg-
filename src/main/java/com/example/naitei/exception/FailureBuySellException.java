package com.example.naitei.exception;

/**
 * 売買失敗エラー
 */

public class FailureBuySellException extends RuntimeException {
	public FailureBuySellException(String msg) {
		super(msg);
	}
}
