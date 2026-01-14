package MethodReference;

import java.util.function.Supplier;

public class SupplierConstructorRef {

	SupplierConstructorRef()
	{
		System.out.println("implementation to supplier using constructor");
	}
	
	public static void main(String[] args) {
		
		Supplier s = SupplierConstructorRef :: new;
		s.get();
	}
	
}
