package HigherOrderFunction;

import java.util.ArrayList;

public class DemoStringOperations {

	public static ArrayList stringOperation(ArrayList<String> al, StringOperations s)
	{
		ArrayList<String> res = new ArrayList<String>();
		for(String s1 : al)
		{
			res.add((String) s.apply(s1));
		}
		return res;
	}
	
	public static void main(String[] args) {
		
		ArrayList<String> al = new ArrayList<String>();
		al.add("Allen");
		al.add("ram");
		al.add("virat");
		al.add("hardik");
		
		StringOperations<String> s1 = (s)->{ return s.toUpperCase(); };
		
		System.out.println( stringOperation(al,s1));
		
		StringOperations<String> s2 = (s)->{ return s.length()+""; };
		System.out.println( stringOperation(al,s2));
		
	}
}
