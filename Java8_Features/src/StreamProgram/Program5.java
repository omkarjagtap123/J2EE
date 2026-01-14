package StreamProgram;

import java.util.ArrayList;

public class Program5 {
public static void main(String[] args) {
	//5.find first element that starting with 'A'
	
	ArrayList<String> al = new ArrayList<String>();
	al.add("Omkar");
	al.add("Ganesh");
	al.add("Ram");
	al.add("Allen");
	al.stream().filter(i->i.startsWith("A")).forEach(System.out::println);
	
}
}
