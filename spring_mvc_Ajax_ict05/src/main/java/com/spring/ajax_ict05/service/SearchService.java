package com.spring.ajax_ict05.service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.Model;

public interface SearchService {

	public void searchList(HttpServletRequest request, HttpServletResponse response, Model model);

}
