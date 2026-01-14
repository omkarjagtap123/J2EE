package Comparable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Demo{

	public static void main(String[] args) {
		
		
		List<Integer> l1 = Arrays.asList(44,12,76,11,5);
		
		System.out.println(l1);
		Collections.sort(l1);;
		System.out.println(l1);
	}
}
