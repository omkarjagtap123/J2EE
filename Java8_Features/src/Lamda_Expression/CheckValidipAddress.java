package Lamda_Expression;

public class CheckValidipAddress {

	public static void main(String[] args) {
		
		String s = "169.163.169.111";
		//System.out.println(s);
		
		String[] s1 = s.split("[.]"); 
		//String[] s1 = s.split("\\.");
		
		int count = 0;
		
		int[] arr = new int[10];
		for(int i=0; i<s1.length; i++)
		{
		arr[i] = Integer.parseInt(s1[i]);
		if(arr[i]>100)
		{
			count++;
		}
		
		}
		if(count==s1.length)
		{
			System.out.println("valid IP address");
		}
		else
		{
			System.out.println("Invalid IP address ");
		}
	}

}
