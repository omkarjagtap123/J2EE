package StreamProgram;

import java.util.ArrayList;
import java.util.Optional;

public class Program32 {
public static void main(String[] args) {
	// 32. Find the shortest string in a list
	ArrayList<String> al = new ArrayList<String>();
	al.add("omkar");
	al.add("ram");
	al.add("allen");
	al.add("sam");
	al.add("virat");
	al.add("MSdhoni");
	
	 Optional<Integer> res=al.stream().map(i->i.length()).max((a,b)->b-a);
	 System.out.println(res);
}
}
