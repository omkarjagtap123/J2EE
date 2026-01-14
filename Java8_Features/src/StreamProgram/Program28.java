package StreamProgram;

import java.util.ArrayList;

public class Program28 {
public static void main(String[] args) {
	// 28. Skip first 3 elements and print rest.
	ArrayList<String> al = new ArrayList<String>();
	al.add("omkar");
	al.add("ram");
	al.add("allen");
	al.add("sam");
	al.add("virat");
	al.add("dhoni");
	
	al.stream().skip(3).forEach(System.out::println);
}
}
