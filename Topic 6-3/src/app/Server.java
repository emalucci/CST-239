package app;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
/**
 * Creates the Server class that acts like
 * an online server for the program to run with
 */
public class Server {
/**
 * 
 * @param args the main arguments for this class
 * that are fun to make the program work
 * @throws IOException
 * Built in I/O Exception handlers for the program
 */
	public static void main(String[] args) throws IOException{
		Server server = new Server();
		server.start(6666);
		
		
		server.cleanup();
	}
	
	private ServerSocket serverSocket;
	private Socket clientSocket;
	private PrintWriter out;
	private BufferedReader in;
	/**
	 * 
	 * @param port is the port at which thing connect
	 * to and data run through with the program
	 * @throws IOException
	 * Built in I/O exception handler for the program
	 */
	public void start(int port) throws IOException{
		System.out.println("Waiting for a Client connection.....");
		serverSocket = new ServerSocket(port);
		clientSocket = serverSocket.accept();
		
		System.out.println("Received a Client connection on port " + clientSocket.getLocalPort());
		out = new PrintWriter(clientSocket.getOutputStream(), true);
		in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
		
		String inputLine;
		while((inputLine = in.readLine()) != null) {
			
			if(".".equals(inputLine)) {
				System.out.println("Got a message to shut the Server down");
				out.println("Quit");
				break;
			}
			else {
				System.out.println("Got a message of: " + inputLine);
				out.println("OK");
			}
			
		}
		System.out.println("server is shut down");
	}
	/**
	 * 
	 * @throws IOException
	 * a built in I/O Exception handler for 
	 * the program
	 */
	public void cleanup() throws IOException {
		in.close();
		out.close();
		clientSocket.close();
		serverSocket.close();
	}
}