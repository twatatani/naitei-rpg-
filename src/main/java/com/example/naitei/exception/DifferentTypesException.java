package com.example.naitei.exception;

/**
 * thing種類の間違いエラー
 */

public class DifferentTypesException extends RuntimeException{
	public DifferentTypesException(String msg) {
		super(msg);
	}
}
