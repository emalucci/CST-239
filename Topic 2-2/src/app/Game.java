package app;
/**
 * Is created to for main string use
 * all values are passed back to this class
 */
public class Game {
/**
 * 
 * @param args is used to obtain values from the other
 * classes to be passed back to the print out statements
 */
	public static void main(String[] args) {
		Bomb weapon1 = new Bomb();
		Gun weapon2 = new Gun();
		weapon1.activate(true);
		weapon2.activate(true);
		weapon1.fireWeapon(10);
		weapon2.fireWeapon(5);
		weapon1.fireWeapon();
		weapon2.fireWeapon();
	}
}