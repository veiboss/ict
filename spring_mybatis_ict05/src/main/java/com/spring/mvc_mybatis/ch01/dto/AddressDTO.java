package com.spring.mvc_mybatis.ch01.dto;

public class AddressDTO {

	//멤버 변수
//	private int userId;	//fk
	private String userAddress;

	public AddressDTO() {
		super();
	}

//	public AddressDTO(String userAddress) {
//		super();
//		this.userAddress = userAddress;
//	}

	public String getUserAddress() {
		return userAddress;
	}

	public void setUserAddress(String userAddress) {
		this.userAddress = userAddress;
	}
	
	
}
//
//user_id 	 NUMBER(2),
//user_address VARCHAR2(50),