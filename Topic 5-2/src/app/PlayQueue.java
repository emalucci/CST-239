package app;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
/**
 * Creates the main string and the public class
 * PlayQue to run the program from
 */
public class PlayQueue {
	/**
	 * 	
	 * @param args the main arguments for the program
	 * that returns the selected elements to be printed
	 * out for the user
	 */
	public static void main(String[] args) {
		Queue<String> stringQueue = new LinkedList<String>();
		stringQueue.offer("Mark Reha");
		stringQueue.add("Mary Reha");
		stringQueue.offer("Justine Reha");
		stringQueue.add("Brinna Reha");
		
		Queue<Integer> integerQueue = new LinkedList<Integer>();
		integerQueue.add(1);
		integerQueue.offer(-1);
		integerQueue.add(5);
		integerQueue.offer(10);
		
		System.out.println(integerQueue);
		System.out.printf("Integer Queue Tests: size is %d and head element is %d\n", integerQueue.size(), integerQueue.peek());
		
		Iterator<String> itr = stringQueue.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}