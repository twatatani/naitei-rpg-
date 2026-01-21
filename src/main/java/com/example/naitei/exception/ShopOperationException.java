package com.example.naitei.exception;

/**
 * shop内でユーザー操作が原因のエラー
 */
public class ShopOperationException extends RuntimeException {
	public ShopOperationException(String msg) {
		super(msg);
	}
}
