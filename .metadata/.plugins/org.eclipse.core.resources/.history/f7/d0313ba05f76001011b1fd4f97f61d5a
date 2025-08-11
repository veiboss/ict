package com.spring.mvc_mybatis.ch02.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.spring.mvc_mybatis.ch02.dto.UserDTO_02;

@Repository
public class UserDAOImpl_ch02 implements UserDAO_ch02{

	@Autowired
	private SqlSession sqlSession;
	
	@Override
	public List<UserDTO_02> getboardInfo_1() {
		System.out.println("DAO - getBoardInfo_1");
		
		List<UserDTO_02> list = sqlSession.selectList("com.spring.mvc_mybatis.ch02.dao.UserDAO_ch02.getboardInfo_1");
		return list;
	}

	@Override
	public List<UserDTO_02> getboardInfo_2() {
		System.out.println("DAO - getBoardInfo_2");
		List<UserDTO_02> list = sqlSession.selectList("com.spring.mvc_mybatis.ch02.dao.UserDAO_ch02.getboardInfo_2"); 
		return list;
	}

}
