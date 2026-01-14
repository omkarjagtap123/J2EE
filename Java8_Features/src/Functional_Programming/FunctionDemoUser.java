package Functional_Programming;

public class FunctionDemoUser {
public static void main(String[] args) {
	
	FunctionDemo obj = new FunctionDemo();
	
	System.out.println(obj.m1().apply("Omkar"));
	
	Function f = obj.m1();
	
	System.out.println(obj.m2(f));//7
}
}
