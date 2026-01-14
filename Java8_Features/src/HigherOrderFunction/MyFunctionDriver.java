package HigherOrderFunction;

import java.util.Arrays;

public class MyFunctionDriver {

	public static void main(String[] args) {
		
		int[] a = {10,20,30};
		new FunctionImp().hof(a, x->x*x);
		System.out.println(Arrays.toString(a));
	}

}

