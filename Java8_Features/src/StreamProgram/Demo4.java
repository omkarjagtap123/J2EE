package StreamProgram;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Demo4 {
public static void main(String[] args) {
	
	ArrayList<String> al = new ArrayList<String>();
	al.add("ram");
	al.add("Chagan");
	al.add("sham");
	al.add("ganesh");
	al.add("mahesh");
	al.add("ramesh");
	al.add("ram");
	al.add("ganesh");
	
	System.out.println(al.stream().limit(3).toList());
	
	System.out.println(al.stream().collect(Collectors.groupingBy(i->i,Collectors.counting())));
	
	System.out.println(al.stream().skip(3).toList());
	
	
	
	
}
}
