package StreamProgram;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Program25 {
public static void main(String[] args) {
	
	// 25. Group strings by their length.
	ArrayList<String> al = new ArrayList<String>();
	al.add("omkar");
	al.add("ram");
	al.add("allen");
	al.add("sam");
	al.add("virat");
	al.add("dhoni");
	System.out.println(al.stream().collect(Collectors.groupingBy(i->i.length())));
}
}
