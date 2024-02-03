package app;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
/**
 * Creates the Client class and holds
 * the main string for the program to run by
 */
public class Client {
	
	private Socket clientSocket;
	private PrintWriter out;
	private BufferedReader in;
	
	
	/**
	 * Entry method for the Server application (for testing only).
	 * 
	 * @param args holds the arguments for the 
	 * program to run by
	 * @throws IOException
	 * Built in I/O Exception handler for the 
	 * program
	 */
	public static void main(String[] args) throws IOException{
		Client client = new Client();
		client.start("127.0.0.1", 6666);
		
		String response;
		for(int count = 0; count < 10; ++count) {
			String message;
			if(count != 9) {
				message = "Hello from Client " + count;
			}
			else {
				message = ".";
			}
			response = client.sendMessage(message);
			
			System.out.println("Server response was " + response);
			if(response.equals("q"))
				break;
		}
		client.cleanup();
	}
	
	/**
	 * 
	 * @param ip the parameters for the IP
	 * @param port parameters for the port
	 * @throws UnknownHostException
	 * An exception handler for if the host is unknown 
	 * @throws IOException
	 * Built in I/O Exception handler for the 
	 * program
	 */
	public void start(String ip, int port) throws UnknownHostException, IOException{
		clientSocket = new Socket(ip,port);
		
		out = new PrintWriter(clientSocket.getOutputStream(), true);
		in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
	}
	
	/**
	 * Send a Message to the server
	 * 
	 * @param msg Message to send
	 * @return Response back from the Server
	 * @throws IOException Thrown if anything bad happens from any of the networking classes.
	 */
	public String sendMessage(String msg) throws IOException{
		out.println(msg);
		
		return in.readLine();
	}
	
	
	/**
	 * Cleanup logic to close all the network connections
	 * 
	 * @throws IOException Thrown if anything bad happens from the networking classes.
	 */
	public void cleanup() throws IOException{
		in.close();
		out.close();
		clientSocket.close();
	}
}
