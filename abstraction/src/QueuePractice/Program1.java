package QueuePractice;

import java.util.PriorityQueue;



public class Program1 
{
	//Queue follows fifo
	//priorityqueue is executed in java as min heap
	//min heap is the minimum value should come first position
	//methods of priorrity quue: poll() and peek()
	//peek() will fetch value
	//poll() will fetch and remove that value
	public static void main(String[] args) {
		
		PriorityQueue q = new PriorityQueue();
		
		q.add(10);
		q.add(30);
		q.add(1);
		q.add(20);
		q.add(3);
		
		System.out.println(q.poll());
		System.out.println(q);
		
		System.out.println(q.peek());
		System.out.println(q);
		
	}
}
