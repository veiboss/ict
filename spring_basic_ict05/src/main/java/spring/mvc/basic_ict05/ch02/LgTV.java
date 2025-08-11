package spring.mvc.basic_ict05.ch02;

public class LgTV implements TV{
	
	

	public LgTV() {}

	@Override
	public void powerOn() {
		System.out.println("ÄÑÀú¶ù");
	}

	@Override
	public void powerOff() {
		System.out.println("²¨Àú¶ù");
	}

	@Override
	public void volumeUp() {
		System.out.println("¿Ã¶ó°¡¶ù");
	}

	@Override
	public void volumeDown() {
		System.out.println("³»·Á°¡¶ù");
	}
	
}
