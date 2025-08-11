package com.spring.mvc_mybatis.ch02.dto;

public class BoardDTO_02 {
	
	private int boardNum;
	private String boardTitle;
	private String boardContent;
//	private int userId;	//fk
	
	public BoardDTO_02(int boardNum, String boardTitle, String boardContent) {
		super();
		this.boardNum = boardNum;
		this.boardTitle = boardTitle;
		this.boardContent = boardContent;
	}
	
	public BoardDTO_02() {
		super();
	}
	
	public int getBoardNum() {
		return boardNum;
	}

	public void setBoardNum(int boardNum) {
		this.boardNum = boardNum;
	}

	public String getBoardTitle() {
		return boardTitle;
	}

	public void setBoardTitle(String boardTitle) {
		this.boardTitle = boardTitle;
	}

	public String getBoardContent() {
		return boardContent;
	}

	public void setBoardContent(String boardContent) {
		this.boardContent = boardContent;
	}

}
//board_num    NUMBER(3) PRIMARY KEY,
//board_title  VARCHAR2(50),
//board_content VARCHAR2(100),
//user_id 	 NUMBER(2),
