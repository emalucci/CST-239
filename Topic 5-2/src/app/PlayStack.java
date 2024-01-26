package app;

import java.util.Iterator;
import java.util.Stack;
/**
 * Creates the public class PlayStack and
 * the main string for the program to be run
 * from
 */
public class PlayStack {
	/**
	 * 	
	 * @param args the main arguments for the program
	 * that returns the selected elements to be printed
	 * out for the user
	 */
	public static void main(String[] args) {
		
		Stack<String> stringStack = new Stack<String>();
		stringStack.push("Mark Reha");
		stringStack.push("Mary Reha");
		stringStack.push("Justine Reha");
		stringStack.push("Brianna Reha");
		
		Stack<Integer> integerStack = new Stack<Integer>();
		integerStack.push(1);
		integerStack.push(-1);
		integerStack.push(5);
		integerStack.push(10);
		
		System.out.println(integerStack);
		System.out.printf("Integer Stack Tests: size %d and 2nd element is %d\n", integerStack.size(), integerStack.elementAt(1));
		
		Iterator<String> itr = stringStack.iterator();
		while(itr.hasNext()) {
			System.out.println(stringStack.pop());
		}
	}
}
