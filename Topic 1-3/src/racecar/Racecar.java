package racecar;

import car.Engine;
import car.Tire;
/**
 * Creates the Reacecar class to be called by other 
 * classes throughout the program
 */
public class Racecar {
/**
 * Initializes the Tires and Engine class
 * Sets the totalDistanceTraveled to 0 to start
 * the program
 */
	private Tire[] tires;
	private Engine engine;
	public float totalDistanceTraveled = 0;
/**
 * Sets up the public class Racecar with 4 new tires with
 * a psi of 32
 */
	public Racecar() {
		tires = new Tire[4];
		for( int i = 0; i < tires.length; i++) {
			tires[i] = new Tire(32);
		}
		engine = new Engine();
	}
/**
 * 	
 * @return false if the PSI is less than 32
 * passes the value on to other classes to be
 * used to see if the program can run or not
 */

	public boolean checkTirePressure() {
		for( int i = 0; i < tires.length; i++) {
			if(tires[i].getPsi() < 32) {
				return false;
			}
		}
		return true;
	}
	
/**
 * Checks for the tire pressure and if it is to low
 * has an output Print statement
 */
	public void startRacecar() {
		if(checkTirePressure()) {
			engine.startEngine();
		}
		else {
			System.out.println("Tire pressue is to low to start up the engine.");
		}
	}
	
	/**
	 * Is set to stop the engine when user tells
	 * the program to do so
	 *
	 */
	public void stopRacecar() {
		engine.stopEngine();
	}
	
	/**
	 * This method restarts the distance traveled and restarts the engine
	 * does not return a value, it just restarts the race
	 */
	public void restart() {
		totalDistanceTraveled = 0;
		engine.stopEngine();
		engine.startEngine();
	}
	
	/**
	 * This method calculates total distance the race car traveled
	 * 
	 * @param  speed  the mph the race car is traveling at
	 * @param  time   how long the car is driving
	 * @return  the total distance traveled
	 */
	public float run(int speed, int time) {
		if (!this.engine.isRunning) {
			System.out.println("You're engine is off! The car didn't move...");
			return 0;
		}
		float hours = (float) time / 60;
		hours =  hours / 60;
		totalDistanceTraveled += speed * hours;
		return totalDistanceTraveled;
	}
	
	
}
