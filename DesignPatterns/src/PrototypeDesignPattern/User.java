package PrototypeDesignPattern;

import java.util.Arrays;

public class User {

	public static void main(String[] args) {
		
		int[] a = {10,20,30};
		
		int[] b = a.clone();
		
		System.out.println(a);
		System.out.println(b);
		
		b[0]=2000;
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
	}
}
