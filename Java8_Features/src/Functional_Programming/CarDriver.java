package Functional_Programming;

public class CarDriver {
public static void main(String[] args) {
	
	CarTest ct = new CarTest();
	Car c = ct.test();
	c.mileage();//Hello
	
	ct.abc(c);//Hello
}
}
