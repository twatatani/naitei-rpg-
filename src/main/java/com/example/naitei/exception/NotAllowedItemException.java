package com.example.naitei.exception;

/**
 * アイテムボックスにアイテムを入れられない場合に発生する例外
 */

public class NotAllowedItemException extends RuntimeException {
	public NotAllowedItemException(String msg) {
		super(msg);
	}
}
