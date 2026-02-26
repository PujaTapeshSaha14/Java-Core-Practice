package Collection;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class priorityQueuePrac {
	
	void minPriorityQueue() {
		Queue<Integer> num = new PriorityQueue<>();
		num.offer(40); 
		num.offer(20);
		num.offer(30);
		num.offer(70);
		num.offer(10);
		
		System.out.println(num);
		System.out.println(num.poll()); //First Comes out 
		System.out.println(num);
		System.out.println(num.peek()); //Next Inline to come out

	}
	void maxPriorityQueue() {
		Queue<Integer> num = new PriorityQueue<>(Comparator.reverseOrder());
		num.offer(40); 
		num.offer(20);
		num.offer(30);
		num.offer(70);
		num.offer(10);
		
		System.out.println(num);
		System.out.println(num.poll()); //First Comes out 
		System.out.println(num);
		System.out.println(num.peek()); //Next Inline to come out

	}
	public static void main(String args[])
	{
		priorityQueuePrac obj = new priorityQueuePrac();
		obj.minPriorityQueue();
		obj.maxPriorityQueue();
	}
}
