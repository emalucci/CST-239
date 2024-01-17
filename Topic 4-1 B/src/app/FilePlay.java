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
	 * Copy's the data within inFile and output in outFile.
	 * The program also checks for exceptions if the file isn't found, IOException and NullPointer
	 * 
	 * @param InFile The text file that gets read from 
	 * @param OutFile The output file that is created and output text
	 * @return int returns number based on exception
	 * 
	 */
	@SuppressWarnings("resource")
	private static int copyFile(String InFile, String OutFile) {
		BufferedReader in = null;  
		BufferedWriter out = null;
		try {
			in = new BufferedReader(new FileReader(InFile));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return -1;
		}
		
		try {
			out = new BufferedWriter(new FileWriter(OutFile));
		} 
		catch (IOException e) {
			e.printStackTrace();
			return -2;
		}
		
		
		int c;
		try {
			while(( c = in.read()) != -1) {
				out.flush();
				out.write(c);
			}
		} 
		catch(NullPointerException e) {
			e.printStackTrace();
			return -1;
		}
		catch (IOException e) {
			e.printStackTrace();
			return -2;
		}
		return 0;
		 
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
		int err = FilePlay.copyFile("InUsers.text","OutUsers.text");
		
		switch(err) {
			case 0:
				System.out.println("File was copied successfully");
				break;
			case -1:
				System.out.println("File could not be opened.");
				break;
			case -2:
				System.out.println("File I/O error");
				break;
		}
		
	}
}