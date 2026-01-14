package Hard;

public class Number {

	//wajp to print numbers from 1 to 100 and each number is printed by a thread

	public  void print(int i)
	{
		System.out.println(Thread.currentThread().getName()+"-->"+i);
	}
}
