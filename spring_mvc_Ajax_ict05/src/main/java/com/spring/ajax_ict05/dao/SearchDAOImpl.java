package com.spring.ajax_ict05.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.spring.ajax_ict05.dto.SearchDTO;

@Repository
public class SearchDAOImpl implements SearchDAO{
	
	@Autowired
	private SqlSession sqlSession;
	
	@Override
	public List<SearchDTO> searchList(String keyword) {
		System.out.println("SearchDAOImpl - searchList()");
		
		List<SearchDTO> list = sqlSession.selectList("com.spring.ajax_ict05.dao.SearchDAO.searchList", keyword);
		return list;
		}
	}
