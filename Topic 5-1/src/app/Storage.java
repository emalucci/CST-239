package app;
/**
 * 
 * @param <T> creates the public class Storage
 * and is the main string to run the program.
 */
public class Storage<T> {

	private T s = null;
	
	/**
	 * 
	 * @param s creates the Generic Storage
	 * class of "s"
	 */
	public Storage(T s) {
		this.s = s;
	}
	
	/**
	 * Prints the array
	 * 
	 * @return template returns the data that is created by the constructor
	 * 
	 */
	public T getData() {
		return this.s;
	}
	/**
	 * 
	 * @param args the main arguments for the program
     * that returns the selected elements to be printed
     * out for the user
	 */
	public static void main(String[] args) {
		Storage<String> storage1 = new Storage<String>("Mark Reha");
		System.out.println("This is the data " + storage1.getData());
		Storage<Integer> storage2 = new Storage<Integer>(0);
		System.out.println("This is the data " + storage2.getData());
	}
}