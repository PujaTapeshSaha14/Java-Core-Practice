package Collection;

//FIFO
import java.util.LinkedList;
import java.util.Queue;

public class queuePrac {
	public static void main(String args[])
	{
		Queue<Integer> num = new LinkedList<>();
		num.offer(10); 
		num.offer(20);
		num.offer(30);
		
		System.out.println(num);
		System.out.println(num.poll()); //First Comes out 
		System.out.println(num);
		System.out.println(num.peek()); //Next Inline to come out

	}
}
