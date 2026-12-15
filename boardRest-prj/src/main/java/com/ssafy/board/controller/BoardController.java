package com.ssafy.board.controller;

import java.net.URI;
import java.sql.SQLException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.ssafy.board.service.BoardService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ssafy.board.model.Board;
import com.ssafy.board.model.Member;



@RestController //모든 메서드가 @ResponseBody 어노테이션 붙인 효과
@RequestMapping("/boards")
public class BoardController {
	private final BoardService service;
	
	public BoardController(BoardService service) {
		this.service = service;
	}
	
	@GetMapping("/")
	@ResponseBody //화면x, jackson이 자바객체를 json형식으로 데이터만 반환하는 어노테이션(RESTful)
	public ResponseEntity<List<Board>> list(@RequestParam(defaultValue = "") String keyword) throws SQLException { 
		List<Board> boards = service.getBoardList(keyword);
		return ResponseEntity.status(HttpStatus.OK).body(boards); //비축약형
	}
	
	@GetMapping("/{no}")
	public ResponseEntity<Board> detail(@PathVariable int no) throws SQLException {
		Board board = service.getBoardDetail(no);
		if (board == null) {
			return ResponseEntity.notFound().build(); //축약형
		}
		return ResponseEntity.ok().body(board);
	}
	
	//restApi는 자원중심 url로, url 같아도 메서드 다를 수 있음
	//requsetBody : 요청으로 들어온 json을 자바객체로 바인딩해 받음
	@PutMapping("/{no}")
	public ResponseEntity<Void> update(@PathVariable int no, @RequestBody Board board) throws SQLException {
		if (! service.updateBoard(no, board)) {
			return ResponseEntity.internalServerError().build();
		}
		return ResponseEntity.noContent().build(); //204no_content: 응답 본문이 없는 성공 //본문없을 땐 build()
	}
	
	@DeleteMapping("/{no}")
	public ResponseEntity<Void> delete(@PathVariable int no) throws SQLException {
		if(! service.deleteBoard(no)) {
			return ResponseEntity.internalServerError().build();
		}
		
		return ResponseEntity.noContent().build(); 
	}
	
	//session을 따로 꺼내지 않고 패러미터로 받을 수 있음
	@PostMapping("/")
	public ResponseEntity<Board> write(@RequestBody Board board, HttpSession session) throws SQLException {
		Member loginMember = (Member) session.getAttribute("loginMember");
		int generatedKey = service.writeBoard(board, loginMember.getMemberId());
		//응답에 uri 헤더붙이기
		//URI: 자원을 식별하는 문자열(넓은의미)
		URI uri = URI.create("/boards/" + generatedKey);
		return  ResponseEntity.created(uri).body(board);
	}
	
}

