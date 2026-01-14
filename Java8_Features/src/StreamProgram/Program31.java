package StreamProgram;

import java.util.ArrayList;

public class Program31 {
public static void main(String[] args) {
	 //31. Find the longest string in a list
	ArrayList<String> al = new ArrayList<String>();
	al.add("omkar");
	al.add("ram");
	al.add("allen");
	al.add("sam");
	al.add("virat");
	al.add("MSdhoni");
	
	System.out.println(al.stream().map(i->i.length()).max((a,b)->a-b));
}
}
