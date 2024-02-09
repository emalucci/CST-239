package test;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
/**
 * Creates the TestRunner class to test the 
 * TestAssertions class and give a print out
 * statement if the it passed or failed
 */
public class TestRunner {
/**
 * 
 * @param args holds the main arguments the program
 * needs to run and test the program code that is in
 * the TestAssertion class
 */
    public static void main(String[] args) {
        Result result = JUnitCore.runClasses(TestAssertions.class);

        for (Failure failure : result.getFailures()) {
            System.out.println("A JUnit test failed: " + failure.toString());
        }

        System.out.println("The JUnit Tests " + (result.wasSuccessful() ? "Passed" : "Failed"));
    }
}