package StreamProgram;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Demo1 {
public static void main(String[] args) {
	
ArrayList<String> al = new ArrayList<>();
	
	for(int i=0 ;i< 40; i++)
	{
		 al.add(i+2+"");
	}
	al.add(null);
	al.add(null);
	al.add("");
	al.add("");
	System.out.println(al);
	System.out.println("\n Remove empty strings from a list.");
	List<String> res = al.stream().filter(i->i!=null).collect(Collectors.toList());
	System.out.println(res);
	
	System.out.println("\n Remove empty strings from a list.");
	List<String> res1 = al.stream().filter(i->i!="").collect(Collectors.toList());
	System.out.println(res1);
	
	System.out.println("\nFind the maximum value from a list");
	
}
}
