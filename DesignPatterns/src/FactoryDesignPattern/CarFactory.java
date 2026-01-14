package FactoryDesignPattern;

public class CarFactory 
{

	public static Car carMethod()
	{
		return new CarDriver();
	}
	
	public static void main(String[] args) {
		
		Car c = CarFactory.carMethod();
		System.out.println(c);
	}
}
