package app;
/**
 * Creates the Bomb class and extends it to the
 * Weapons class
 */
public class Bomb extends Weapon{
	
	/**
	 * Creates the first print out statement
	 */
	public void fireWeapon(int power) {
		System.out.println("In Bomb.fireWeapon() with a power of " + power);
	}
	
	/**
	 * Creates the second print out statement and sets
	 * the  power to 10
	 */
	public void fireWeapon() {
		System.out.println("In overload Bomb.fireWeapon()");
		super.fireWeapon(10);
	}

	/**
	 * Creates the last print out statement when the Bomb class
	 * is enabled in the main class
	 */
	public void activate(boolean enable) {
		System.out.println("In the Bomb.active() with an enable of " + enable);
	}
}