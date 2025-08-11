package spring.mvc.basic_ict05.ch05;

public class LgTV implements TV{

	AppleSpeaker apple = new AppleSpeaker();
	String brand;
	String price;
	String bounsPoint;
	
	// ÁÖ¼Ò°ª
	// brand
	// price
	// bounsPoint
	
	public LgTV(AppleSpeaker apple, String brand, String price, String bounsPoint) {
		this.apple = apple;
		this.brand = brand;
		this.price = price;
		this.bounsPoint = bounsPoint;
	}
	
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
	public void printInfo() {
		System.out.println("ÁÖ¼Ò : " + apple);
		System.out.println("ºê·£µå : " + brand);
		System.out.println("price : " + price);
		System.out.println("bounsPoint : " + bounsPoint);
	}
	
}
