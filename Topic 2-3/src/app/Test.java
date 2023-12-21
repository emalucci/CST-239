package app;
/**
 * Creates the main class where the values from the other
 * class will be passed through to see if they will meet 
 * the if/else condition for the printout statements
 */
public class Test {
	/**
	 * 
	 * @param args is the main arguments in the program
	 * creates person1, person2 and person3 while setting
	 * person3 equal to person1
	 * Then looks for the values passed back from the Person class
	 * to see what condition is met in the if/else statements
	 */
	public static void main(String[] args) {
		
		Person person1 = new Person("Justine","Reha");
		Person person2 = new Person("Brianna","Reha");
		Person person3 = new Person(person1);
		
		if(person1 == person2) 
			System.out.println("These persons are identical using ==");
		else
			System.out.println("These persons are not identical using ==");
		
		if(person1.equals(person2)) 
			System.out.println("These persons are identical using equals()");
		else
			System.out.println("These persons are not identical using equals()");
		
		if(person1.equals(person3)) 
			System.out.println("These copied person is identical using equals()");
		else
			System.out.println("These copied person is not identical using equals()");
		
		System.out.println(person1);
		System.out.println(person2.toString());
		System.out.println(person3);
			
		
	}
}