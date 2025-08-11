package spring.mvc.basic_ict05.ch10;

import javax.annotation.*;

import org.springframework.stereotype.Component;

@Component("LgTV") // getBean("lgtv")을 사용하기에 붙임
public class LgTV implements TV {

	/*
	 * @Qualifier("sony") : 자격부여 의미 객체가 여러개 일때(인터페이스 의미) 어떤 객체를 할당할지를 기술하며,
	 * 특정객체의 이름을 이용해서 의존성주입한다.
	 * 
	 * Quilifier 생략시 에러메시지 => expected single matching bean but found 2: apple,sony
	 * Speaker speaker = new SonySpeaker();
	 * Speaker speaker = new AppleSpeaker();
	 * 
	 */
	@Resource(name = "sony")
	private Speaker speak;// Speaker 자식객체가 여러개이므로 에러 =>
	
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
//		System.out.println("올라가랏");
//		apple = new AppleSpeaker();
		speak.volumeUp();
	}

	@Override
	public void volumeDown() {
//		System.out.println("내려가랏");
//		apple = new AppleSpeaker();
		speak.volumeDown();
	}

}
