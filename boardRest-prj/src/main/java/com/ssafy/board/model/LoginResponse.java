package com.ssafy.board.model;

public class LoginResponse {
	private int memberId; 
	private String id; //pw는 보안상 만들지않음
	
	
	
	public LoginResponse(int memberId, String id) {
		super();
		this.memberId = memberId;
		this.id = id;
	}
	public int getMemberId() {
		return memberId;
	}
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	
}
