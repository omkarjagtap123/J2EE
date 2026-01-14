package FactoryDesignPattern;

import java.util.ArrayList;
import java.util.Iterator;

public class Demo
{
	public static void main(String[] args) {
		
	
	ArrayList<Integer> al = new ArrayList<>();
	al.add(10);
	al.add(30);
	al.add(-1);
	
	//iterator() is factory method which is inside in interator interface 
	//using abstraction we can use factory design pattern 
	//iterator and listiterator are example of factory design patttern.
	//getConnection(), getEntityManager(), getTransaction(), createStatement() are used  factory design patterns
	
	
	//backward compatibility(default method)
	
	Iterator<Integer> i = al.iterator();
	System.out.println(i);
	
	while(i.hasNext())
	{
		System.out.println(i.next());
	}
}
}