package com.ssafy.board.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ssafy.board.mapper.BoardMapper;
import com.ssafy.board.model.Board;

@Service
public class BoardService {
	private final BoardMapper mapper;
	
	public BoardService(BoardMapper boardMapper) {
		this.mapper = boardMapper;
	}
	
	public List<Board> getBoardList(String keyword) throws SQLException {
		return mapper.select(keyword);
	}

	public Board getBoardDetail(int no) throws SQLException {
		mapper.increaseViewCnt(no);
		return mapper.findByNo(no);
	}
	
	//생성된 글의 pk반환
	public int writeBoard(Board board, int memberId) throws SQLException {
	
		mapper.insert(board, memberId); //패러미터로 넘긴 board 객체에 mybatis가 setNo()로 pk 세팅함
		return board.getNo();
	}

	//1행이 잘 수정되면 true 반환
	public boolean updateBoard(int no, Board board) throws SQLException {
		board.setNo(no);
		return mapper.update(board) == 1;
	}

	public boolean deleteBoard(int no) throws SQLException {	
		return mapper.delete(no) == 1;
	}
	
}
