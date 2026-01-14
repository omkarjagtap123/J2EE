package Functional_Programming;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class SupplierDriver {

	public static void main(String[] args) {
		
		//if we have one statement then you can ignore parenthesis too.
		Supplier<Integer> s1 = ()-> 10;
		System.out.println(s1.get());//10
		
		Supplier<LocalDate> s2 = ()->{ return LocalDate.now(); };
		System.out.println(s2.get());//2025-09-19
		
		Supplier<Employee> s3 = ()->{ return new Employee(); };
		System.out.println(s3.get());//Functional_Programming.Employee@3f99bd52
		
		Supplier<LocalDateTime> s4 = ()->{ return LocalDateTime.now(); };
		System.out.println(s4.get());//2025-09-19T17:29:55.835578300
		
		Supplier<Character> s5 = ()->{ return "Hello".charAt(0); };
		System.out.println(s5.get());//H
		
		Supplier<String> s6 = ()-> { return "Ram "+"Sham"; };
		System.out.println(s6.get());//Ram Sham
		
		Supplier<Boolean> s7 = ()->{ return 10%2==0; };
		System.out.println(s7.get());//true
		
		
	}

}
