package FactoryDesignPattern;

public class factoryPatternShapeDriver {

	public static void main(String[] args) {
		
		Shape obj1 = ShapeFactory.getCircleObject();
		System.out.println(obj1); //Circle@5ca881b5
		obj1.draw();//circle drawing..
	}
}
