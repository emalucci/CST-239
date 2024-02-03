package app;
import java.lang.Thread;
/**
 * Creates the MyThread1 class that extends its
 * property to the Thread to allow for execution 
 * to run concurrently. 
 */
public class MyThread1 extends Thread {

	/**
	 * Prints a message when the code is 
	 * called  upon by the main string 
	 */
	public void run() {
			System.out.println("MyThread1 is running" );
	}
	
}