package app;
/**
 * Creates the interface WeaponInterface class
 * to have properties passed to it, and send its
 * own properties to the Game class
 */
public interface WeaponInterface {
	

	/**
	 * Creates the properties for fireWeapon 
	 */
	public void fireWeapon();
	
	/**
	 * 
	 * @param power
	 * returns the power for fireWeapon 
	 * to the main class
	 */
	public void fireWeapon(int power);
	
	/**
	 * 
	 * @param enable
	 * Set the parameter to be enabled
	 * when the activate property is met
	 */
	public void activate(boolean enable);
}