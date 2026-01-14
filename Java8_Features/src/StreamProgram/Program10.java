package StreamProgram;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Program10 {
public static void main(String[] args) {
	
	// 10. Remove null values from a list.
	
	ArrayList<String> al = new ArrayList<String>();
	al.add("OMKAR");
	al.add("VIRAT");
	al.add("DHONi");
	al.add(null);
	al.add(null);
	System.out.println(al);
	System.out.println(al.stream().filter(i->i!=null).collect(Collectors.toList()));
}
}
