package AnonymousClass;

public class VehicleUser {

	public static void main(String[] args) {
		
		Vehicle v = new Vehicle();
		v.transport( new Engine() {

			@Override
			public void engineType() {
				System.out.println("Turbo engine");
				
			}
		});
		
		//Turbo engine
	}
}
