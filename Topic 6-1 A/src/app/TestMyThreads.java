package app;
/**
 * Creates the TestMyThreads class that
 * holds the main string and arguments for 
 * the program to be run by
 */
public class TestMyThreads {

	/**
	 * Used for testing MyThread1, and MyThread2
	 * 
	 * @param args holds the arguments which the 
	 * program runs by
	 */
	public static void main(String args[]) {
		
		MyThread1 thread1 = new MyThread1();
		thread1.start();
		
		Runnable runnable = new MyThread2();
		Thread thread2 = new Thread(runnable);
		thread2.start();
	}
}