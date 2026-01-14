package StreamProgram;

import java.util.ArrayList;

public class Program6 {
public static void main(String[] args) {
	//6/.Find any element that ends with "z".
	

	ArrayList<String> al = new ArrayList<String>();
	al.add("Omkar");
	al.add("Ganesh");
	al.add("Ram");
	al.add("Allen");
	al.add("Benz");
	al.stream().filter(i->i.endsWith("z")).forEach(System.out::println);
}
}
