package StreamProgram;

import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo5 {
public static void main(String[] args) {
	
	String s = "aabcdadefaertdyfbkj55687ghvjcejh uefeiuehcj ecbheucn hwweveeczfewroiegimw";
	ArrayList<Character> al1 = new ArrayList();
	for(int i=0; i<s.length(); i++)
	{
		al1.add(s.charAt(i));
	}
	System.out.println("first way to count same character ");
	 Map<Object,Long> res = al1.stream().collect(Collectors.groupingBy(c->c,Collectors.counting()));
			 
	System.out.println(res);
	
	System.out.println("Second way using chars() to count same character ");
	
	Map<Object,Long> res1 = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
	
	System.out.println(res1);
	
	//stream only applicable for collections
	
	System.out.println("Display character which occured once :");
	res1.entrySet().stream().filter(e->e.getValue()==1).forEach(e->System.out.println(e.getKey()));
	
	
}
}
