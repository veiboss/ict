package com.spring.ajax_ict05.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.ajax_ict05.HomeController;
import com.spring.ajax_ict05.service.SearchService;
import com.spring.ajax_ict05.service.SearchServiceImpl;

@Controller
public class JQueryAjaxController {

	@Autowired
	private SearchServiceImpl service;

	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	//1. dataType: 'text'인 경우
	@RequestMapping("/basic1.jq")
	public String basic(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /basic1.jq>>>");
		
		
		return "jquery/basic1";
	}
	
	@RequestMapping("/basic1_next.jq")
	public String basic1_next(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /basic1_next.jq>>>");
		
		
		return "jquery/basic1_next";
	}
	
	//1. dataType: 'param'인 경우
	@RequestMapping("/basic2.jq")
	public String basic2(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /basic2.jq>>>");
		
		
		return "jquery/basic2";
	}
	
	@RequestMapping("/basic2_next.jq")
	public String basic2_next(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /basic2_next.jq>>>");
		
		
		return "jquery/basic2_next";
	}
	
	//1. dataType: 'xml'인 경우 -----------------
	@RequestMapping("/basic3.jq")
	public String basic3(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /basic3.jq>>>");
		
		
		return "jquery/basic3";
	}

	//1. dataType: 'JSON'인 경우 -----------------
	@RequestMapping("/basic4.jq")
	public String basic4(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /basic4.jq>>>");
		
		
		return "jquery/basic4";
	}

	//1. dataType: 'JSON'인 경우 -----------------
	@RequestMapping("/basic5.jq")
	public String basic5(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /basic5.jq>>>");
		
		
		return "jquery/basic5";
	}
	
	@RequestMapping("/basic5_next.jq")
	public String basic5_next(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /basic5_next.jq>>>");
		
		String jsonInfo = request.getParameter("jsonInfo");
		
		// https://mvnrepository.com/ 접속 => json.simple 검색 => 1.1.1선택
		// https://mvnrepository.com/ 접속 => json.Databind 검색 => 2.14.1선택
		//import org.json.simple.parser.JSONParser;
		JSONParser jsonParser = new JSONParser(); 
		
		try {
			//import org.json.simple.jsonObject;
			JSONObject jsonObject =  (JSONObject)jsonParser.parse(jsonInfo);
			System.out.println("--- 회원정보 ---");
			
			//콘솔에 출력
			System.out.println("이름 : " + jsonObject.get("name") );
			System.out.println("전번 : " + jsonObject.get("tel") );
			System.out.println("주소 : " + jsonObject.get("address") );
			System.out.println("이메일 : " + jsonObject.get("email") );
			
			request.setAttribute("name" , jsonObject.get("name"));
			request.setAttribute("tel" , jsonObject.get("tel"));
			request.setAttribute("address" , jsonObject.get("address"));
			request.setAttribute("email" , jsonObject.get("email"));
		} catch (ParseException e) {//import org.json.simple.parser.ParseException;
			e.printStackTrace();
		}
		
		return "jquery/basic5_next";
	}
	
	//------------------- 실시간 검색(중요) --------------------------
	@RequestMapping("/search.jq")
	public String search(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /search.jq>>>");
		
		
		return "search/search";
	}
	
	@RequestMapping("/search_next.jq")
	public String search_next(HttpServletRequest request, HttpServletResponse response, Model model)
		throws ServletException, IOException{
		logger.info("<<< url => /search_next.jq>>>");
		
		service.searchList(request, response, model);
		return "search/search_next";
	}
	
	
	
}
