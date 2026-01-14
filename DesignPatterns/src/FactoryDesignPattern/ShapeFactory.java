package FactoryDesignPattern;

public class ShapeFactory {
	
	//helper method
	public static Shape getCircleObject()
	{
		return new Circle();
	}
}
