package AnonymousClass;

abstract class Car1 {

	public abstract void engineType();
	
	
	public static void main(String[] args) {
		
		Car1 c1 = new Car1() {
			public void engineType() {
				System.out.println("turbo engine");
			}
		};
		c1.engineType();//turbo engine
	}
}
