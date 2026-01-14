package Lamda_Expression;

public class CheckValidPassword {

	public static void main(String[] args) {
		
		String s = "Java6541";
		
		boolean firstChar = false;
		boolean isDigit = false;
		boolean isSpecial  = false;
		if(s.length()==8)
		{
			
		char[] ch = s.toCharArray();
		
		if(Character.isUpperCase(ch[0]))
		{
			firstChar = true;
		}
		for(int i=0; i<ch.length; i++)
		{
			if(Character.isDigit(ch[i]))
			{
				isDigit = true;
			}
		}
		for(int i=0; i<ch.length; i++)
		{
			if(!Character.isLetterOrDigit(ch[i]))
			{
				isSpecial = true;
			}
		}
		
		}
		else
		{
			System.out.println("Password should have atleast 8 character ");
		}
		
		if(firstChar && isDigit && isSpecial)
		{
			System.out.println("All condition satisfied");
		}
		else
		{
			System.out.println("Not satisfied");
		}
	}
	

}
