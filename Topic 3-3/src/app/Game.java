package app;
/**
 * Creates the Game class and is hold of 
 * the main string where the program is run from
 */
public class Game {

	
	/**
	 * 
	 * @param weapon
	 * sets the parameters for the Weapon
	 * and pass the information onto the other
	 * classes 
	 */
	private static void fireWeapon(WeaponInterface weapon) {
		if (weapon instanceof Bomb) {
			System.out.println("---------> I am a Bomb");
		}
		weapon.activate(true);
		weapon.fireWeapon(5);
	}
/**
 * 	
 * @param args holds the main arguments for the 
 * program, initiates two new weapons as Bomb and Gun
 * then it passes that information to the other classes 
 */
	public static void main(String[] args) {
		
		WeaponInterface[] weapons = new WeaponInterface[2];
		weapons[0] = new Bomb();
		weapons[1] = new Gun();
		
		for(int x=0; x < weapons.length; ++x) {
			fireWeapon(weapons[x]);
		}
		
	}
	
	
}