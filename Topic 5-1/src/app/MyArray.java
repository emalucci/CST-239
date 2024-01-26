package app;
/**
 * Creates the main string and MyArray
 * class to run the program.
 */
public class MyArray {
	
	/**
	 * 
	 * @param <E> creates the "E" array to have
	 * elements be added to it later
	 * @param inputArray the array that gets printed
	 */
	public <E extends Number> void printArray(E[] inputArray) {
		
		for(E element: inputArray) {
			System.out.printf("%s ", element);
		}
	}
	/**
	 * 	
	 * @param args the main arguments for the program
	 * that returns the selected elements to be printed
	 * out for the user
	 */
	public static void main(String[] args) {
		
		Integer[] intArray = {1,2,3,4,5,5};
		Double[] doubleArray = { 1.1,2.2,3.3,4.4};
		Float[] floatArray = { 0.0f, 1.0f, 2.5f, 3.5f};
		
		MyArray myarray = new MyArray();
		System.out.println("Array integerArray contains:");
		myarray.printArray(intArray);
		System.out.println("\nArray doubleArray contains:");
		myarray.printArray(doubleArray);
		System.out.println("\nArray floatArray contains:");
		myarray.printArray(floatArray);
	}
	
}