package com.spring.aop_ict05.basic;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		AbstractApplicationContext ctx = 
				new GenericXmlApplicationContext("aopContext_01.xml");
		
		Member member = (Member)ctx.getBean("member");
		
		// 핵심관심 Member정보 출력
		member.getMemberInfo();
		
		ctx.close();
		
		
		// Main.java 우클릭 > Run As > Java Application
		
	}
}
