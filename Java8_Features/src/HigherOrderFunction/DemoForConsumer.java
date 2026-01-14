package HigherOrderFunction;

public class DemoForConsumer {

		public static void forEach(int[] a, Consumer c)
		{
			for(int i : a)
			{
				c.accept(i);
			}
		}
		
		
	public static void main(String[] args) {
		
		Consumer<Integer> c = ( j )-> { System.out.println(j*2); };
		
		Consumer<Integer> c1 = ( j )-> { System.out.println(j*j); };
		
		int[] a = {10,30,60,-1,4};
		
		System.out.println();
		DemoForConsumer.forEach(a, c);
		System.out.println();
		DemoForConsumer.forEach(a, c1);
	}

}
