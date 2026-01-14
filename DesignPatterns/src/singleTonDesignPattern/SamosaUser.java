package singleTonDesignPattern;

public class SamosaUser {
public static void main(String[] args) {
	
	Samosa s = Samosa.getSamosa();
	System.out.println(s.hashCode());
	
	Samosa s2 = Samosa.getSamosa();
	System.out.println(s2.hashCode());
	
	
}
}
