package StreamProgram;

import java.util.ArrayList;

public class Program3 {
public static void main(String[] args) {
	//3.convert all string to uppercase
	
	ArrayList<String> al = new ArrayList<String>();
	al.add("omkar");
	al.add("ganesh");
	al.add("ram");
	al.stream().map(i->i.toUpperCase()).forEach(System.out::println);
}
}
