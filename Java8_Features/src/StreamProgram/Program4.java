package StreamProgram;

import java.util.ArrayList;

public class Program4 {
//4.convert all string to lowercase
	
	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("OMKAR");
		al.add("VIRAT");
		al.add("DHONi");
		al.stream().map(i->i.toLowerCase()).forEach(System.out::println);

	}
}
