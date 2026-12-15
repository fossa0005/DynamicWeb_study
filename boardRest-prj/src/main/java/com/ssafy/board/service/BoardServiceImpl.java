package com.ssafy.board.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ssafy.board.dao.BoardDao;
import com.ssafy.board.model.Board;

@Service
public class BoardServiceImpl implements BoardService {
	private final BoardDao dao;
	
	public BoardServiceImpl(BoardDao dao) {
		this.dao = dao;
	}
	
	@Override
	public List<Board> getBoardList(String keyword) throws SQLException {
		return dao.select(keyword);
	}

	@Override
	public Board getBoardDetail(int no) throws SQLException {
		dao.increaseViewCnt(no);
		return dao.findByNo(no);
	}
	\
	//생성된 글의 pk반환
	@Override
	public int writeBoard( Board board, int memberId) throws SQLException {
		dao.insert(board, memberId); //패러미터로 넘긴 board 객체에 mybatis가 setNo()로 pk 세팅해서 반환
		return board.getNo();
	}

	@Override
	public boolean updateBoard(int no, Board board) throws SQLException {
		board.setNo(no);
		return dao.update(board) == 1;
	}

	@Override
	public boolean deleteBoard(int no) throws SQLException {	
		return dao.delete(no) == 1;
	}

	
	
}
