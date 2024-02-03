package app;
/**
 * Creates the CounterWorker class,
 * holds the main string and arguments to 
 * run the program from
 */
public class CounterWorker {
	
	/**
	 * Tests Counter and CounterThread Class
	 * 
	 * @param args holds the arguments that will
	 * be used to run the program
	 * @throws InterruptedException
	 * An exception handler that will throw an
	 * exception when there is an interruption 
	 */
	public static void main(String args[]) throws InterruptedException
	{
		System.out.println("This is the inital value of the Counter " + Counter.getCount());
		
		int numberCounters = 1000;
		
		CounterThread[] counters = new CounterThread[numberCounters];
		for(int x = 0; x < 1000; ++x) {
			counters[x] = new CounterThread();
		}
		
		for(int x = 0; x < 1000; ++x) {
			counters[x].start();
		}
		
		for(int x = 0; x < 1000; ++x) {
			counters[x].join();
		}
		
		System.out.println("This is the end value of the Counter " + Counter.getCount());
	}
}