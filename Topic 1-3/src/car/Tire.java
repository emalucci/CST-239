package car;
/**
 * Creates the class Tire to pass information 
 * throughout the program
 */
public class Tire {
	
	private int psi;
	
	/**
	 * 
	 * @param psi calls the int value  set in
	 * Racecar class to passed on
	 */
	public Tire(int psi) {
		this.psi = psi;
	}
	
	/**
	 * 
	 * @return returns the PSI that is set
	 * Racecar class
	 */
	public int getPsi() {
		return psi;
	}
}