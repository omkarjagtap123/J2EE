package mapPractice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

//Que: why we move from list to map 
//Answer : because map is faster than list here in list values fetch but in 
// github.com/hariprasanth-jcode 

//Exercise
//coding bat => map1 , map2 for practice


public class mapVSlist
{
	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		
		for(int i=0; i<1000; i++) {
			al.add(i);
		}
		
		//System.out.println(al);
		
		long start = System.nanoTime();
		al.contains(900);
		long end = System.nanoTime();
		System.out.println("Time taken for list :"+(end-start));
		
		
		HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
		
		for(int i=0; i<1000; i++) {
			map.put(i,i);
		}
		
		
		//System.out.println(map);
		
		long start1 = System.nanoTime();
		map.containsKey(900);
		long end1 = System.nanoTime();
		System.out.println("Time taken for map "+(end1-start1));
		
		if(((end-start) > (end1-start1)))
		{
			System.out.println("Map is faster");
		}
		else
		{
			System.out.println("List is faster");
		}
	}

}
