package Lamda_Expression;

public class Ddriver {

	public static void main(String[] args) {


		D obj = (a,b)-> { return a+b; };
		
		System.out.println(obj.m1(10, 70.12));	
	}
}
