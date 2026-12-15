package com.ssafy.board.service;

import java.sql.SQLException;
import java.util.List;
import com.ssafy.board.model.Board;

public interface BoardService {

	public List<Board> getBoardList(String keyword) throws SQLException;
	
	public Board getBoardDetail(int no) throws SQLException;
	
	//생성된 글의 pk반환
		public int writeBoard(Board board, int memberId) throws SQLException;
	
	//1행이 잘 수정되면 true 반환
	public boolean updateBoard(int no, Board board) throws SQLException;
	
	public boolean deleteBoard(int no) throws SQLException;
	
	
}
