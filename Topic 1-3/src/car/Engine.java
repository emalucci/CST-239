package car;
/**
 * Creates the Engine class to pas information 
 * to other classes and to the main string
 */
public class Engine {
/**
 * Sets isRuning to False to begin the program
 * then allows to to be changed based on if startEngine
 * is true or false
 */
	public boolean isRunning = false;

	/**
	 * Returns the value true if the Engine is running 
	 */
	public void startEngine() {
		isRunning = true;
	}
	
/**
 * Returns the values false if the Engine is not running
 */
	public void stopEngine() {
		isRunning = false;
	}
}