package app;
/**
 * Creates the Calculator class be the
 * main string and where the program will
 * run from 
 */
public class Calculator {
    /**
     * 
     * @param a set to an integer
     * @param b set to an integer
     * @return will return the values
     * for when "a" is added to "b"
     */
	public int add(int a, int b) {
		return a + b;
	}
	   /**
     * 
     * @param a set to an integer
     * @param b set to an integer
     * @return will return the values
     * for when "b" is subtracted from "a"
     */
	public int subtract(int a, int b) {
		return a - b;
	}
	   /**
     * 
     * @param a set to an integer
     * @param b set to an integer
     * @return will return the values
     * for when "a" is multiplied by "b"
     */
	public int multiply(int a, int b) {
		return a * b;
	}
	   /**
     * 
     * @param a set to an integer
     * @param b set to an integer
     * @return will return the values
     * for when "a" is divided by"b"
     */
	public int divide(int a, int b) {
		return a / b;
	}
	/**
	 * 
	 * @param args holds all the arguments for the 
	 * program and holds the printout statements that will 
	 * pass values to the console box and perform the calculation
	 * for each of the equations
	 */
	public static void main(String[] args) {
		Calculator calc = new Calculator();
		System.out.println("Adding 1 + 2 is " + calc.add(1, 2));
		System.out.println("Subtracting 2 from 1 is " + calc.subtract(2, 1));
		System.out.println("Multiplication of 10 and 2 is " + calc.multiply(10, 2));
		System.out.println("Division of 10 by 2 is " + calc.divide(10, 2));
		
	}
}