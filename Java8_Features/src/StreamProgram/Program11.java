package StreamProgram;

import java.util.ArrayList;

public class Program11 {
public static void main(String[] args) {
	//11. Remove empty strings from a list
	
	ArrayList<String> al = new ArrayList<String>();
	al.add("OMKAR");
	al.add("VIRAT");
	al.add("DHONi");
	al.add(null);
	al.add(null);
	al.add("");
	al.add("");
	al.stream().filter(i->i!="").forEach(System.out::println);
}
}
