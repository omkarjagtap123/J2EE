package QueuePractice;

import java.util.PriorityQueue;

//wajp to remove n'th minimum element  from an array or list or Queue
public class nthMinimum 
{
	public static void main(String[] args) {
		
		PriorityQueue<Integer> q = new PriorityQueue<>();
		q.add(10);
		q.add(30);
		q.add(1);
		q.add(20);
		q.add(3);
		
		int min = 0;
		int n = 3;
		for(int i =0 ; i<n; i++)
		{
			min = q.poll();
		}
		
		System.out.println(min);
	}
}
