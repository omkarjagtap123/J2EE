package StreamProgram;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Program27 {
public static void main(String[] args) {
	// 27. Join all strings with comma separator.

	ArrayList<String> al = new ArrayList<String>();
	al.add("omkar");
	al.add("ram");
	al.add("allen");
	al.add("sam");
	al.add("virat");
	al.add("dhoni");
	
	String res = al.stream().collect(Collectors.joining(","));
	System.out.println(res);
}
}
