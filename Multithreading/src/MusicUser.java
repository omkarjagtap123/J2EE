
public class MusicUser {

	public static void main(String[] args) {
		
		Music m = new Music();
		MusicThread1 t1 = new MusicThread1(m);
		MusicThread2 t2 = new MusicThread2(m);
		t1.start();
		t2.start();
		
	}
}
//wajp to print numbers from 1 to 100 and each number is printed by a thread

//wajp to print number from 1 to 50 create individual thread from all the prime numbers in the range

//wajp to create an array , create a thread for every number which is prime number in an array.
