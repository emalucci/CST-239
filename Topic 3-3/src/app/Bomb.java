package app;
/**
 * Creates the Bomb class and pass the 
 * properties on to the WeaponInterface class
 */
public class Bomb implements WeaponInterface{
	
	/**
	 * Creates the Print out statement and adds
	 * the power at the end of the statement
	 */
	@Override
	public void fireWeapon(int power) {
		System.out.println("In Bomb.fireWeapon() with a power of " + power);
	}
	
	/**
	 * Creates the Print out statement when a 
	 * condition it met
	 */
	@Override
	public void fireWeapon() {
		System.out.println("In Bomb.fireWeapon()");
	}

	/**
	 * Creates the Print out statement when a 
	 * condition it met
	 */
	@Override
	public void activate(boolean enable) {
		System.out.println("In the Bomb.active() with an enable of " + enable);
	}
}