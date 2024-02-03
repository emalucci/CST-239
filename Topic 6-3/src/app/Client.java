package app;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
/**
 * Creates the client class so we can have something
 * to connect to with the server
 */
public class Client {
	
	private Socket clientSocket;
	private PrintWriter out;
	private BufferedReader in;
	/**
	 * 
	 * @param args the main arguments for the class
	 * where they can be called on to run the program
	 * @throws IOException
	 * Built in I/O Exception handler for the 
	 * program
	 * @throws InterruptedException
	 * An exception thrower that will throw an exception
	 * if connection is interrupted 
	 */
	public static void main(String[] args) throws IOException, InterruptedException{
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
			
			Thread.sleep(5000);
		}
		client.cleanup();
	}
/**
 * 	
 * @param ip sets the parameters for the IP
 * @param port sets the parameters for the port
 * @throws UnknownHostException
 * An exception thrower, that is cast when the
 * host is unknown to the program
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
	 * 
	 * @throws IOException
	 * Built in I/O Exception handler for the 
	 * program
	 */
	public void cleanup() throws IOException{
		in.close();
		out.close();
		clientSocket.close();
	}
}
