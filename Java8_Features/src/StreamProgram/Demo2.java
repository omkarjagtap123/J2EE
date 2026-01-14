package StreamProgram;

import java.util.ArrayList;
import java.util.List;

public class Demo2 {
public static void main(String[] args) {
	
	ArrayList<ArrayList<Integer>> al = new ArrayList<>();
	
	ArrayList<Integer> al1 = new ArrayList();
	al1.add(2);
	al1.add(-1);
	al1.add(15);
	al1.add(-4);
	
	ArrayList<Integer> al2 = new ArrayList();
	al2.add(100);
	al2.add(-100);
	al2.add(19);
	al2.add(-6);
	
	al.add(al1);
	al.add(al2);
	
	System.out.println(al);
	
	al.stream().forEach(list->list.stream().forEach(l->System.out.println(l)));
	
	System.out.println("=================");
	List<Integer> res = al.stream().flatMap(list->list.stream()).toList();
	
	System.out.println(res);
}
}
