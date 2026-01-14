package StreamProgram;

import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

public class Program45 {
public static void main(String[] args) {
	// 45. Count word frequency in a sentence.
	ArrayList<String> al = new ArrayList<String>();
	al.add("OMKAR");
	al.add("VIRAT");
	al.add("DHONi");
	al.add("OMKAR");
	Map<Object, Long> a = al.stream().collect(Collectors.groupingBy(i->i,Collectors.counting()));
	System.out.println(a);
}
}
