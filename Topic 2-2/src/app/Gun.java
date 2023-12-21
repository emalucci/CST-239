package app;
/**
 * Creates the Gun class and extends to the
 * Weapon class
 */
public class Gun extends Weapon{
/**
 * Sets the print out statement for Gun
 */
	public void fireWeapon(int power) {
		System.out.println("In Gun.fireWeapon() with a power of " + power);
	}
	
	/**
	 * Sets the print out statement for gun and the power as 5
	 */
	public void fireWeapon() {
		System.out.println("In overload Gun.fireWeapon()");
		super.fireWeapon(5);
	}

	/**
	 * Sets the out print statement that enables the gun
	 */
	public void activate(boolean enable) {
		System.out.println("In the Gun.active() with an enable of " + enable);
		
	}
}