package spring.mvc.basic_ict05.ch04;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class Main {
	public static void main(String[] args) {

		System.out.println("[방법2. xml에서 객체 생성 후 IoC 컨테이너를 이용해서 로딩]");
		
		/* 1. IoC(Inversion of Control) 컨테이너를 구동한다.
	       * 1-1. Main 클래스가 스프링설정파일(appContext_01.xml)을 로딩하여 IoC 컨테이너를 구동
	       * 1-2. 스프링 설정파일에 <bean>으로 등록된 SamsungTV 객체를 생성
	       * 1-3. xml 생성 : src/main/resources 우클릭 > New > Spring Bean Configuration file 선택
	       */
		
		//GenericXmlApplicationContext => 파일 시스템이나 클래스 경로에 있는 xml 설정파일
		//로딩하여 구동하는 컨테이너.
		AbstractApplicationContext context =
		new GenericXmlApplicationContext("appContext_04.xml");
		
		/*
	       * 2. IoC 컨테이너로부터 getBean() 메서드로 "samsungTV" 객체를 요청(lookup)
	       * getBean(id) => id 속성은 컨테이너로부터 <bean> 객체를 요청할 때 사용하므로, 반드시 스프링 컨테이너가 생성한 객체들 사이에서 유일해야 한다.
	       */

		SamsungTV tv = (SamsungTV) context.getBean("tv");

		tv.powerOff();
		tv.powerOn();
		tv.volumeDown();
		tv.volumeUp();
		
		tv.printInfo();
		
		context.close();
	}
}
