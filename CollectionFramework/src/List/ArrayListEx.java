package List;

import java.util.ArrayList;

public class ArrayListEx {

	public static void main(String[] args) {


		ArrayList al = new ArrayList();
		al.add(10);
		al.add(20);
		al.add("abc");
		al.add(false);
		
		al.add(2, 30.2);
		
		for(int i=0; i<al.size(); i++)
		{
			System.out.println(al.get(i));
		}
		System.out.println("-----------------------------");
		System.out.println(al.get(0));
		al.set(1, 40);
		al.remove(4);
		if(al.contains(10))
		{
			System.out.println("yes");
		}
		else {
			System.out.println("no");
		}
		
		al.clear();
		System.out.println(al);
		
		System.out.println(al.isEmpty());
		

	}

}
