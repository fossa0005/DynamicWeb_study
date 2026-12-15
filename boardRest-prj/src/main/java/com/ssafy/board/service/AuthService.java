package com.ssafy.board.service;

import org.springframework.stereotype.Service;

import com.ssafy.board.exception.UnauthorizedException;
import com.ssafy.board.mapper.MemberMapper;
import com.ssafy.board.model.LoginRequest;
import com.ssafy.board.model.Member;



@Service
public class AuthService {
	private final MemberMapper mapper;

	public AuthService(MemberMapper mapper) {
		this.mapper = mapper;
	}
	
	//틀리면 예외던지고 맞으면 멤버객체 반환
	public Member login(LoginRequest loginRequest) throws UnauthorizedException {
		Member member = mapper.findById(loginRequest.getId());
		
		if(member == null) {
			throw new UnauthorizedException("존재하지 않는 id입니다");
		} else if(! member.getPw().equals(loginRequest.getPw())) {
			throw new UnauthorizedException("비밀번호가 틀립니다");
		}
		
		return member;
	}
	
	
}
