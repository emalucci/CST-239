package app;

import java.util.Arrays;
/**
 * Creates the public class Test to have the information that 
 * is passed to the other two classes
 */
public class Test {
	/**
	 * 
	 * @param args hold the main arguments for the program
	 * Stores the initial data set for each person
	 */
		public static void main(String[] args) {
			
			Person[] persons = new Person[4];
			persons[0] = new Person("Justine","Reha", 36);
			persons[1] = new Person("Brianna","Reha", 53);
			persons[2] = new Person("Mary","Reha", 6);
			persons[3] = new Person("Mark","Reha", 35);
			Arrays.sort(persons);
			for(int x=0;x < 4;++x) {
				System.out.println(persons[x]);
			}
		}
	}