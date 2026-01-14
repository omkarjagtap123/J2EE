package MethodReference;

public class NumberDriver {

	public static void main(String[] args) {
		
		Number obj = MathOperation :: add5;
		System.out.println(obj.num(10));
		
		Number obj1 = MathOperation :: multiply;
		System.out.println(obj.num(20));
		
		MathOperation m1 = new MathOperation();
		Number obj2 = m1 :: diff5;
		System.out.println(obj.num(30));
	}

}
