package Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


//stream pipeline => Initialization,intermediate process, terminal operation 
public class StreamStringUser {
public static void main(String[] args) {
	
	ArrayList<String> al = new ArrayList<>();
	al.add("Allen");
	al.add("Miller");
	al.add("King");
	al.add("Virat");
	//al.add(null);
	
	
	
	System.out.println("Convert string to uppercase");
	StreamString.of(al).forEach(i->System.out.println(i.toUpperCase()));
	
	System.out.println("Strings starts with 'A'");
	
	StreamString.of(al).filter(i->i.startsWith("A")).forEach(System.out::println);
	
	System.out.println("Strings contain 'e'");
	
	StreamString.of(al).filter(i->i.contains("e")).forEach(System.out::println);
	
	List res  =al.stream().filter(i->i!=null).toList();
	System.out.println(res);
	
	al.stream().filter(i->i!=null).forEach(System.out::println);
	
	//before java 16 collect() is used to store instead of tolist()
	//toList() came in java16
	al.stream().filter(i->i.length()>4).collect(Collectors.toList());
	
	//wajp to find length of all the strings within arraylist.
	//Stream.of(al).map(i->i.length()).forEach(System.out::println);
	//al.stream().map(i->i.length()).forEach(System.out::println);
	StreamString.of(al).forEach(i->System.out.println(i.length()));
	
	
	//wajp to remove null value from the list
	StreamString.of(al).filter(i->i!=null).forEach(System.out::println);
	
	//wajp to print only the string data from an arraylist those have characters more than 4
	
	
	//wajp to get list of cubes of a numbers from an arraylist
	
	int[] a = {10,20,30,40,5,60,99};
	System.out.println("Program to print array : ");
	Arrays.stream(a).forEach(System.out::println); 
	
	System.out.println("wajp to print even number from array : ");
	Arrays.stream(a).filter(i->i%2==0).forEach(System.out::println);
	
	System.out.println("wajp to to perform square of every number in an integer array if number is odd: ");
	
	Arrays.stream(a).filter(i->i%2!=0).map(i->i*i).forEach(System.out::println);
	
	System.out.println("toArray()");
	Arrays.stream(a).filter(i->i%2!=0).map(i->i*i).toArray();
	System.out.println("toList");
	
	//of method is only for list
	
}
}
