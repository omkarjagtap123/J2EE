package RecordDemo;

public class StudentUser {
public static void main(String[] args) {
	
	Student s1 = new  Student(1,"Allen",90);
	Student s2 = new Student(1,"Allen",90);
	
	System.out.println(s1);
	System.out.println(s2);
	
	System.out.println(s1==s2);//false
	System.out.println(s1.equals(s2));//true
	
	
	
	
}
}
