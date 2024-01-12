package app;
/**
 * Creates the Gun class and implements it 
 * to the WeaponInterface class
 */
public class Gun implements WeaponInterface{

	
	/**
	 * Creates the Print out statement when a 
	 * condition it met
	 */
	@Override
	public void fireWeapon(int power) {
		System.out.println("In Gun.fireWeapon() with a power of " + power);
	}
	
	/**
	 * Creates the Print out statement when a 
	 * condition it met for overload
	 */
	@Override
	public void fireWeapon() {
		System.out.println("In overload Gun.fireWeapon()");
	}

	/**
	 * Creates the Print out statement when a 
	 * condition it met for the enabled and activate
	 * in the main class
	 */
	@Override
	public void activate(boolean enable) {
		System.out.println("In the Gun.active() with an enable of " + enable);
		
	}
}