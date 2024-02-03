package app;
/**
 * Creates the ServerApp class that is the
 * main class the program will run from
 */
public class ServerApp {
/**
 * 
 * @param args creates and hold the arguments
 * for the main class to run the program
 * @throws InterruptedException a programmed
 * exception cacher/thrower when the program 
 * is ran
 */
	public static void main(String[] args) throws InterruptedException {
		ServerThread serverThread = new ServerThread();
		serverThread.start();
		for(int i = 0; i< 1000; i++) {
			System.out.println(".");
			
			Thread.sleep(5000);
		}
		
		
		
	}
}