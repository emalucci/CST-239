package app;

import java.io.IOException;
/**
 * Creates the class ServerThread to extend to
 * the class Thread so information can be  passed
 * between the classes
 */
public class ServerThread extends Thread{
	
	public void run() {
		
		Server server = new Server();
		try {
			server.start(6666);
			server.cleanup();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
}