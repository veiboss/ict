package spring.mvc.basic_ict05.ch07;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		AbstractApplicationContext context = 
				new GenericXmlApplicationContext("appContext_07.xml");
		
		LgTV tv = (LgTV) context.getBean("tv");
		
		tv.powerOff();
		tv.powerOn();
		tv.volumeDown();
		tv.volumeUp();
		context.close();
	}

}
