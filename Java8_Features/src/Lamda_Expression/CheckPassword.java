package Lamda_Expression;



public class CheckPassword {

	public static void main(String[] args) {
		
		String s = "Java@123";
		
		int countAlpha = 0;
		int countDigit = 0;
		int countSpecial = 0;
		
		char[] ch = s.toCharArray();
		
		for(int i=0; i<ch.length; i++)
		{
			if((ch[i]>='A' && ch[i]<='Z')||(ch[i]>='a' && ch[i]<='z'))
			{
				
				if(ch[i]>='A' && ch[i]<='Z')
				{
					countAlpha++;
				}
			}
				else if(ch[i]>='0' && ch[i]<='9')
				{
					countDigit++;
				}
			
				else
				{
					countSpecial++;
			}
		}
		
		if(ch.length>=8 && countAlpha>=1 && countDigit>=1 && countSpecial>=1)
		{
			System.out.println("valid password");
		}
		else
		{
			System.out.println("Invalid password");
		}

	}

}
