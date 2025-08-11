package spring.mvc.basic_ict05.ch08;

import org.springframework.stereotype.Component;

@Component("apple")
public class AppleSpeaker {

	
	public void volumeUp() {
		System.out.println("올라간다~");
	};
	
	public void volumeDown() {
		System.out.println("내려간다~");
	};
	
}
