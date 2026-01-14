package StreamProgram;

import java.util.ArrayList;

public class Program29 {
public static void main(String[] args) {
	// 29. Limit to first 5 elements and print.
	ArrayList<String> al = new ArrayList<String>();
	al.add("omkar");
	al.add("ram");
	al.add("allen");
	al.add("sam");
	al.add("virat");
	al.add("dhoni");
	
	al.stream().limit(3).forEach(System.out::println);
}
}
