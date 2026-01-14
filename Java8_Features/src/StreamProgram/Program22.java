package StreamProgram;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Program22 {
public static void main(String[] args) {
	//22. Find second highest number in a list.
	ArrayList<Integer> al = new ArrayList<>();
	al.add(22);
	al.add(10);
	al.add(-67);
	al.add(101);
	al.add(45);
	al.add(-8);
	
	List<Integer> res =al.stream().sorted((a,b)->b-a).skip(1).toList();
	System.out.println(res.get(0));
	//System.out.println(res);
}
}
