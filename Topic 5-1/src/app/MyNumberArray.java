package app;
/**
 * Creates the main string and the public
 * class MyNumnerArry to run the program
 */
public class MyNumberArray {
	
/**
 * 
 * @param <E> create the "E" array for elements to
 * be later put into
 * @param inputArray the array that gets printed
 */
	public <E> void printArray(E[] inputArray) {
		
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
		Character[] charArray = { 'H','E','L','L','O'};
		
		MyNumberArray myarray = new MyNumberArray();
		System.out.println("Array integerArray contains:");
		myarray.printArray(intArray);
		System.out.println("\nArray doubleArray contains:");
		myarray.printArray(doubleArray);
		System.out.println("\nArray characterArray contains:");
		myarray.printArray(charArray);
	}
	
}
