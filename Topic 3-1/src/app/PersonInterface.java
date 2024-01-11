package app;
/**
 * Create the public PersonInterface Class to implement the 
 * walk, run,  isRunning 
 */
public interface PersonInterface {
	
	/**
	 * implementation of walking method
	 */
	public void walk();
	
	/**
	 * implementation of run method
	 */
	public void run();
	
	/**
	 * implementation of isRunning method
	 * @return Returns the values if conditions
	 * are met 
	 */
	public boolean isRunning();
}