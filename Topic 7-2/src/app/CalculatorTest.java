package app;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameter;
import org.junit.runners.Parameterized.Parameters;
import java.util.Arrays;
import java.util.Collection;
import org.junit.Assert;
import org.junit.Assume;
/**
 * Creates he CalculatorTest class to
 * perform the functions of a calculator
 */
@RunWith(Parameterized.class)
public class CalculatorTest {

	enum Type {ADD, SUBTRACT, MULTIPLY, DIVIDE};
	/**
	 * sets the type of operation that will
	 * be performed by the calculator
	 */
	@Parameter(0)
	public Type type;
	/**
	 * creates a set array to a1 to pass
	 * the values inside the array to the
	 * different operations
	 */
	@Parameter(1)
	public int a1;
	/**
	 * creates a set array to a2 to pass
	 * the values inside the array to the
	 * different operations
	 */
	@Parameter(2)
	public int a2;
	/**
	 * Creates the functions to get the 
	 * results from the operations that 
	 * the program performs will doing
	 * calculations
	 */
	@Parameter(3)
	public int result;
	/**
	 * Creates the array list for the operations
	 * and pass the values to the functions so that 
	 * they can carry out their performances 
	 * @return this will return the values of the 
	 * arrays when they are passed to through the
	 * functions for them
	 */
	@Parameters
	public static Collection<Object[]> data() 
		{
			Object[][] data = new Object[][] { 
				{Type.ADD,  2 , 1, 3 }, {Type.ADD, 5, 2 , 7},
				{Type.SUBTRACT,  2 , 1, 1 }, {Type.SUBTRACT, 5, 2 , 3},
				{Type.MULTIPLY,  2 , 1, 2 }, {Type.MULTIPLY, 5, 2 , 10},
				{Type.DIVIDE,  2 , 1, 2 }, {Type.DIVIDE, 5, 2 , 2}
																	};
				return Arrays.asList(data);}
	/**
	 * Creates the function to allow for 
	 * the numbers to be added together
	 */
	@Test
	public void testAdd() {
		Assume.assumeTrue(type == Type.ADD);
		Calculator calc = new Calculator();
		Assert.assertEquals(result, calc.add(a1, a2));

		
	}
	/**
	 * Creates the function to allow for 
	 * the numbers to be subtracted from
	 * each other
	 */
	@Test
	public void testSubtract() {
		Assume.assumeTrue(type == Type.SUBTRACT);
		Calculator calc = new Calculator();
		Assert.assertEquals(result, calc.subtract(a1, a2));
		
	}
	/**
	 * Creates the function to allow for 
	 * the numbers to be multiplied by
	 * each other
	 */
	@Test
	public void testMultiply() {
		Assume.assumeTrue(type == Type.MULTIPLY);
		Calculator calc = new Calculator();
		Assert.assertEquals(result, calc.multiply(a1, a2));
		
	}
	/**
	 * Creates the function to allow for 
	 * the numbers to be divided by
	 * each other 
	 */
	@Test
	public void testDivide() {
		Assume.assumeTrue(type == Type.DIVIDE);
		Calculator calc = new Calculator();
		Assert.assertEquals(result, calc.divide(a1, a2));

	}

}