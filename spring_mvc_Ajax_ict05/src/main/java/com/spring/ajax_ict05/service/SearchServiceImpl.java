package com.spring.ajax_ict05.service;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.spring.ajax_ict05.dao.SearchDAO;
import com.spring.ajax_ict05.dao.SearchDAOImpl;
import com.spring.ajax_ict05.dto.SearchDTO;

@Service
public class SearchServiceImpl implements SearchService{

	@Autowired
	private SearchDAO dao;
	
	@Override
	public void searchList(HttpServletRequest request, HttpServletResponse response, Model model) {
		System.out.println("서비스 - searchList()");
		SearchDTO dto = new SearchDTO();
		// 3단계. 화면에서 입력받은 값을 가져오기
		String keyword = request.getParameter("keyword");
		
		// 4단계. 싱글톤 방식으로 DAO 객체생성, 다형성 적용
		//SearchDAO dao = SearchDAOImpl.getInstance();
	
		//5. 검색처리
		List<SearchDTO> list = dao.searchList(keyword);
		
		// 6단계. jsp로 처리결과 전달
		model.addAttribute("list", list);
	}

}
