package MethodReference;

import java.util.function.Function;

public class FunctionConstructorRef {
	
	public static void main(String[] args) {
		
	Function<String,StudentDemo> s = StudentDemo :: new;
	System.out.println(s.apply(""));
	}	
}
