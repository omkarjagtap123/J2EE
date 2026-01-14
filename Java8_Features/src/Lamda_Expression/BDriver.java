package Lamda_Expression;

public class BDriver {
	public static void main(String[] args) {
		
	//3 ways if  single formal arguments is present	
	B obj = (int a)-> { System.out.println(a); };
	
	B obj1 = (a) -> { System.out.println(a); };
	
	B obj2 = a -> { System.out.println(a); };
	
	obj.m1(10);
	obj1.m1(20);
	obj2.m1(98);
	
	}

}
