package Functional_Programming;

public class ConsumerDemoUser {
public static void main(String[] args) {
	
	ConsumerDemo obj = new ConsumerDemo();
	
	obj.m1().accept("Java");//Java
	
	Consumer c = obj.m1();
	obj.m2(c);//J2EE
}
}
