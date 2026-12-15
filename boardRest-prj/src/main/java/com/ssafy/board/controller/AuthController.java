package com.ssafy.board.controller;

import java.sql.SQLException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.board.model.LoginRequest;
import com.ssafy.board.model.LoginResponse;
import com.ssafy.board.model.Member;
import com.ssafy.board.service.AuthService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
public class AuthController {
	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	
	@PostMapping("/login")
	public LoginResponse login(HttpSession session, @RequestBody LoginRequest loginRequest) {
		Member loginMember = authService.login(loginRequest);
		
		session.setAttribute("loginMember", loginMember);
		return new LoginResponse(loginMember.getMemberId(), loginMember.getId());
	}

}
