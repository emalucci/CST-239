package test;

import org.junit.Test;

import app.Calculator;
import org.junit.Assert;
/**
 * Creates the CalculatorTest Class to 
 * test the different functions found in 
 * the program
 */
public class CalculatorTest {
    /**
     * Creates the function to test
     * the addition properties of the
     * calculator
     */
	@Test
	public void testAdd() {
		Calculator calc = new Calculator();
		Assert.assertEquals(3, calc.add(2, 1));
		Assert.assertEquals(7, calc.add(5, 2));
		
	}
	/**
     * Creates the function to test
     * the subtraction properties of the
     * calculator
     */
	@Test
	public void testSubtract() {
		Calculator calc = new Calculator();
		Assert.assertEquals(1, calc.subtract(2, 1));
		Assert.assertEquals(3, calc.subtract(5, 2));
		
	}
	/**
     * Creates the function to test
     * the multiplication properties of the
     * calculator
     */
	@Test
	public void testMultiply() {
		Calculator calc = new Calculator();
		Assert.assertEquals(2, calc.multiply(2, 1));
		Assert.assertEquals(10, calc.multiply(5, 2));
		
	}
	/**
     * Creates the function to test
     * the division properties of the
     * calculator
     */
	@Test
	public void testDivide() {
		Calculator calc = new Calculator();
		Assert.assertEquals(2, calc.divide(2, 1));
		Assert.assertEquals(2, calc.divide(5, 2));
		
	}

}
