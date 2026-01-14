package StreamProgram;

import java.util.ArrayList;
import java.util.Set;
import java.util.stream.Collectors;

public class Panagram {
public static void main(String[] args) {
	
	String s = "abcdefghijklmnopqrstuvwxyreiufvkdkjjz";
	
	s = s.toLowerCase();
	
	Set res = s.chars().mapToObj(c->(char)c).filter(i-> i>='a' && i<='z').collect(Collectors.toSet());
	System.out.println(res.size()==26?" Panagram" : "not panagram");
	
	
}
} 