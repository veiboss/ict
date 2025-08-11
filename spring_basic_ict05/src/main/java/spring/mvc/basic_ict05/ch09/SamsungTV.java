package spring.mvc.basic_ict05.ch09;

import javax.inject.Inject;

import org.springframework.stereotype.Component;

@Component("SamsungTV")
public class SamsungTV implements TV{
	
	@Inject
	SonySpeaker sony = null;

	public SamsungTV() {
		System.out.println("디폴트생성자");
	}

	@Override
	public void powerOn() {
		System.out.println("SamsungTV-powerOn()");
	}

	@Override
	public void powerOff() {
		System.out.println("SamsungTV-powerOff()");
	}

	@Override
	public void volumeUp() {
		System.out.println("SamsungTV-volumeUp()");
		sony.volumeUp();
	}

	@Override
	public void volumeDown() {
		System.out.println("SamsungTV-volumeDown()");
		sony.volumeDown();
	}
	
	

}
