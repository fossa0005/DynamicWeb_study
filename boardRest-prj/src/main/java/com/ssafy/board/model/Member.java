package com.ssafy.board.model;

public class Member {
	String id, pw;
	int memberId;
	
	public Member() {
		
	}
	
	public Member(String id, String pw, int memberId) {
		super();
		this.id = id;
		this.pw = pw;
		this.memberId = memberId;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPw() {
		return pw;
	}

	public void setPw(String pw) {
		this.pw = pw;
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}
	
	

}
