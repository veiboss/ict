package com.spring.mvc_mybatis.ch01.dto;

import java.util.Date;

import com.spring.mvc_mybatis.ch02.dto.BoardDTO_02;

//1:1 => UserDTO(부모) : AddressDTO(자식T) => user 1명이 주소 한개를 가지고 있다.(1:1관계)
public class UserDTO {
	
	
	public UserDTO() {
		super();
	}
	
	public UserDTO(int userId, String userName, Date regDate, AddressDTO addressDTO, BoardDTO_02 boardDTO) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.regDate = regDate;
		this.addressDTO = addressDTO;
	}

	// 멤버변수
	private int userId;
	private String userName;
	private Date regDate;
	private AddressDTO addressDTO;
	private BoardDTO_02 boardDTO;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public Date getRegDate() {
		return regDate;
	}
	public void setRegDate(Date regDate) {
		this.regDate = regDate;
	}
	public AddressDTO getAddressDTO() {
		return addressDTO;
	}
	public void setAddressDTO(AddressDTO addressDTO) {
		this.addressDTO = addressDTO;
	}
	public BoardDTO_02 getBoardDTO() {
		return boardDTO;
	}
	public void setBoardDTO(BoardDTO_02 boardDTO) {
		this.boardDTO = boardDTO;
	}
	@Override
	public String toString() {
		return "UserDTO [userId=" + userId + ", userName=" + userName + ", regDate=" + regDate + ", addressDTO="
				+ addressDTO + ", boardDTO=" + boardDTO + "]";
	}
	
	
}

//user_id 	NUMBER(2) PRIMARY KEY,
//user_name   VARCHAR2(30),
//reg_date    DATE