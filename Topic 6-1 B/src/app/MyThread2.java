package app;
/**
 * Creates the MyThread2 class and extends
 * it properties and values to the Thread
 * object that is passed to the main string
 */
public class MyThread2 implements Runnable{
	
	/**
	 * Prints a message along with which iteration the method is on.
	 */
	public void run() {
		for(int x=0; x< 100;++x) {
			System.out.println("MyThread2 is running iteration" + x);
			try {
				Thread.sleep(500);
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
}
}