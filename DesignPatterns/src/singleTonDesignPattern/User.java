package singleTonDesignPattern;

public class User {

	public static void main(String[] args) {


		Test obj1 = Test.getTest();
		System.out.println(obj1);
		System.out.println(obj1.getA());
		
		 Test obj2 = Test.getTest();
		 System.out.println(obj2);
		 
		 //Usage of single ton design pattern ->
		 // 1. single ton design pattern is used in database connnection 
		 // 2. To create log files (logging)
		 // 3. it is used for thread tool
		 // 4. it is used for configuration or properties manager 
		 

	}

}
