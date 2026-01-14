package StreamProgram;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

public class Demo {
public static void main(String[] args) {
	
	ArrayList<Integer> al = new ArrayList<>();
	
	for(int i=0 ;i< 40; i++)
	{
		 al.add(i+2);
	}
//	al.add(null);
//	al.add(null);
	System.out.println(al);
	
	al.stream().filter(i->i>30).forEach(System.out::println);
	System.out.println();
	
	long c = al.stream().filter(i->i>30).count();
	
	System.out.println("Count of how many element are greater than 30"+c);
	
	System.out.println("\n  Check if any number is divisible by 5.");
	long l1 = al.stream().filter(i->i%5==0).count();
	if(l1>0)
	{
	System.out.println("any number is divisible by 5");
	}
	else {
		System.out.println("any number not divisible by 5");
	}
	
	System.out.println();
	boolean b = al.stream().anyMatch(i->i%5==0);
	if(b==true)
	{
		System.out.println("any number is divisible by 5");
	}
	else {
		System.out.println("any number not divisible by 5");
	}
	
	
	
	System.out.println("\n  Check if all elements are divisible by 5.");
	boolean b1 = al.stream().allMatch(i->i%5==0);
	if(b1==true)
	{
		System.out.println("all number is divisible by 5");
	}
	else {
		System.out.println("all number not divisible by 5");
	}
	
	System.out.println("\nSort the list in ascending order.");
	al.stream().sorted();
	System.out.println(al);
	
	System.out.println("\n Find the maximum value from a list.");
	//Optional is class in java in such a way that it can check whether null value is 
	// present or not (or) it only gives length if null is not present
	Optional<Integer> res = al.stream().max((i,j)->(i-j));
	System.out.println(res);
	System.out.println(res.isPresent());
	System.out.println(res.get());
	
	
}
}
