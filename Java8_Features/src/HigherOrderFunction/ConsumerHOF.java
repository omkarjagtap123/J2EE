package HigherOrderFunction;

import java.util.ArrayList;

import Functional_Programming.Consumer;

public class ConsumerHOF {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(40);
		
		Consumer<Integer> obj = (i)-> { System.out.println(i); };
		//al.forEach(obj);
	}

}
