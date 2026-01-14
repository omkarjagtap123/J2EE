package singleTonDesignPattern;

public class GulabJamunUser {
public static void main(String[] args) {
	
	GulabJamun obj1 = GulabJamun.getGulabJamun();
	System.out.println(obj1.hashCode());//918221580
	GulabJamun obj2 = GulabJamun.getGulabJamun();
	System.out.println(obj2.hashCode());//918221580
	
	GulabJamun2 obj3 = GulabJamun2.getGulabJamun();
	System.out.println(obj2.hashCode());//918221580
	
	GulabJamun2 obj4 = GulabJamun2.getGulabJamun();
	System.out.println(obj2.hashCode());//918221580
}
}
