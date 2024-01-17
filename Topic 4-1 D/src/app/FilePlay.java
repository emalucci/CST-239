package app;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 * Creates the FilePlay class and the main
 * main string of the program from which it
 * will be run by.
 */
public class FilePlay {
	
	/*
	 * Copy's the data within inFile and output the data in a nice format in the outfile.
	 * The program also checks for exceptions if the file isn't found, IOException and NullPointer
	 * 
	 * @param InFile The text file that gets read from 
	 * @param OutFile The output file that is created and output text
	 * @return int returns number based on exception
	 * 
	 */
	private static void copyFile(String InFile, String OutFile) throws FileNotFoundException, IOException{
		BufferedReader in = null;  
		BufferedWriter out = null;

		in = new BufferedReader(new FileReader(InFile));
		out = new BufferedWriter(new FileWriter(OutFile));

		String line;
		while(( line = in.readLine()) != null) {
			String[] tokens = line.split("\\|");
			out.write(String.format("Name is %s %s of age %s\n", tokens[0], tokens[1], tokens[2]));
		}
		
		try {
			if(in != null) {
				in.close();
			}
			if(out != null) {
				out.close();
			}
		}
		catch (IOException e){
			e.printStackTrace();
		}
		 
	}
	/**
	 * 
	 * @param args holds the main arguments 
	 * for the program, checking to see if the inFile
	 * is copied successfully, if the file could open,
	 * and if the was in I/O error when the program was
	 * run. 
	 */
	public static void main(String[] args) {
		try {
			FilePlay.copyFile("InUsers.in","OutUser.out");
			System.out.println("File was copied successfully");
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
			System.out.println("File could not be opened.");
		}
		catch(IOException e) {
			e.printStackTrace();
			System.out.println("File I/O error.");
		}
	}
}