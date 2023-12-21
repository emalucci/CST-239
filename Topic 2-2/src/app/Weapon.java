package app;
/**
 * Weapon class that is create to pass values to the Game Class
 */
public abstract class Weapon {
	/**
	 * 
	 * @param power sets the values for printout statement
	 */
	public void fireWeapon(int power) {
		System.out.println("In Weapon.fireWeapon() with a power of " + power);
	}
	/**
	 * 
	 * @param enable sets the value to enable for the activate weapon
	 * in Game class
	 */
	public abstract void activate(boolean enable);
}