package app;

import java.util.Random;
/**
 * Creates the main class Game that the values will be passed
 * to and run with.
 * Sets the initial Health from 1 to 1,000
 * When run will return the values of:
 * Creating our Super Heros!
 * Super Heros created!
 * Running our games..
 * Then the final statement of either Batman or Superman defeated
 * the other
 */
public class Game {
	/**
	 * 
	 * @param args set the main arguments for the program
	 * and creates the health and allows for the attack between
	 * the two super heros and crowns the victor
	 */
	public static void main(String[] args) {
		Random rand = new Random();
		int health1 = rand.ints(1,(1000+1)).findFirst().getAsInt();
		int health2 = rand.ints(1,(1000+1)).findFirst().getAsInt();
		
		System.out.println("Creating our Super Heros!");
		Superman superman = new Superman(health1);
		Batman batman = new Batman(health2);
		System.out.println("Super Heros created!");
		
		System.out.println("Running our game..");
		while(!superman.isDead() && !batman.isDead()) {
			superman.attack(batman);
			batman.attack(superman);
			
			if(superman.isDead()) {
				System.out.println("Batman defeated superman!");
			}
			if(batman.isDead()) {
				System.out.print("Superman defeated Batman!");
			}
		}
	}
}
