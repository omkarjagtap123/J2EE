package AnonymousClass;

public class Tester {

	public static void main(String[] args) {
		
		Car c = new Car();
		c.engineType();//Turbo engine
		
		Car c1  = new Car() {
			
			public void engineType() {
				System.out.println("V2 engine");
			}
		};
		c1.engineType();//V2 engine
		
	}
}
