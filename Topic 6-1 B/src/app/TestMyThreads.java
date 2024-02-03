package app;
/**
 * Creates the TestMyThread class, that will 
 * hold the main string and arguments that the
 * program will run by
 */
public class TestMyThreads {

	/**
	 * Used for testing MyThread1 and MyThread2 classes
	 * 
	 * @param args holds the arguments that the 
	 * program will run by
	 */
	public static void main(String args[]) {
		
		MyThread1 thread1 = new MyThread1();
		thread1.start();
		
		Runnable runnable = new MyThread2();
		Thread thread2 = new Thread(runnable);
		thread2.start();
	}
}