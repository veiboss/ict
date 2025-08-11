package spring.mvc.basic_ict05.ch08;

import javax.inject.Inject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("lgtv") // getBean("tv")을 사용하기에 붙임
public class LgTV implements TV{
	
//	@Autowired  // 주소값 가져오는 어노테이션
	@Inject
	AppleSpeaker apple = null; //null -> @autowired / @Inject :주소값이 전달된다. (100)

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
		apple.volumeUp();
	}

	@Override
	public void volumeDown() {
//		System.out.println("내려가랏");
//		apple = new AppleSpeaker();
		apple.volumeDown();
	}

}
