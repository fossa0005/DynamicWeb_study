package com.ssafy.board.exception;

public class UnauthorizedException extends RuntimeException {

	public UnauthorizedException(String msg) {
		super(msg); //Throwable 클래스의 생성자에 msg 전달, throwable 클래스 필드변수 
	}
	
	

}
