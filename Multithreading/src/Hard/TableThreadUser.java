package Hard;

public class TableThreadUser {

	public static void main(String[] args) {
		
		Table t = new Table();
		TableThread t1 = new TableThread(t,3);
		TableThread t2 = new TableThread(t, 5);
		t1.start();
		t2.start();
		
	}
}
