package test;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;
/**
 * Creates a class that calls all the 
 * test cases that are being run in the 
 * CalculatorTest class to run them
 */
@RunWith(Suite.class)
@SuiteClasses({ CalculatorTest.class })
public class AllTests {

}
