package static_method;

public class C implements A{

	public int print(int a)
	{
		System.out.println(a/2);
		return 0;
	}
	public static void main(String[] args) {
		
		A obj = new C();
		obj.print(30);
		obj.m1("1000");
		A.m2();
	}
}
