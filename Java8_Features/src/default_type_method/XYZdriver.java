package default_type_method;

public class XYZdriver {

	public static void main(String[] args) {
		
		X obj1 = new Z();
		obj1.m1(); //m1() of Z
		obj1.m2(); //m2() of Z  //m2() of Y
		
		Y obj2 = new Z();
		obj2.m1(); //m1() of Z
		obj2.m2(); //m2() of Z //m2() of Y
	}

}
