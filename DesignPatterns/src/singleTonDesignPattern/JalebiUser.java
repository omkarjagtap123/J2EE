package singleTonDesignPattern;

public class JalebiUser {
public static void main(String[] args) {
	
	Jalebi obj1 = Jalebi.getJalebi();
	System.out.println(obj1.hashCode());//918221580
	
	Jalebi obj2 = Jalebi.getJalebi();
	System.out.println(obj2.hashCode());//918221580
	
	
}
}
