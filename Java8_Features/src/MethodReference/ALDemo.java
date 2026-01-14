package MethodReference;

import java.util.ArrayList;

public class ALDemo {

	public static void main(String[] args) {
		
		ArrayList<String> al = new ArrayList<String>();
		al.add("hardik");
		al.add("kl");
		al.add("rahul");
		
		al.replaceAll(String :: toUpperCase);
		System.out.println(al);
		
		

	}

}
