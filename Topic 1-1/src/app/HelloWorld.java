package app;
/**
 * Creates the HelloWorld class
 */
public class HelloWorld 
{
private void sayHello(String name)
{
	System.out.println("Hello, my name is " + name);
}
/**
 * 
 * @param args sets the arguments for the program
 * and sets the print out statement
 */
	public static void main(String[] args) {
		{
			HelloWorld hello = new HelloWorld();
			hello.sayHello("Evan Malucci.");
		}
	}
}
