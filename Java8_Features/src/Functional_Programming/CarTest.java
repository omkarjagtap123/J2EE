package Functional_Programming;

public class CarTest {

	public Car test()
	{
	Car func = ()->{System.out.println("Hello");};
	//variable = function
	return func;//return function
	}
	
	public void abc(Car func)//function pass 
	{
		func.mileage();
	}
}
