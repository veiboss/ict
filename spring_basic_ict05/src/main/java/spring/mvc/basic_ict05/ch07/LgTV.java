package spring.mvc.basic_ict05.ch07;

import org.springframework.stereotype.Component;

@Component("tv") // getBean("tv")을 사용하기에 붙임
public class LgTV implements TV{

	public LgTV() {
		System.out.println("디폴트 생성자");
	}
	
	@Override
	public void powerOn() {
		System.out.println("켜저랏");
	}

	@Override
	public void powerOff() {
		System.out.println("꺼저랏");
	}

	@Override
	public void volumeUp() {
		System.out.println("올라가랏");
		
	}

	@Override
	public void volumeDown() {
		System.out.println("내려가랏");
	}

}
