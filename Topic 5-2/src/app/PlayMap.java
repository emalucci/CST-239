package app;

import java.util.HashMap;
import java.util.Map;
/**
 * Creates the main string and the PlayMap
 * public class where the program will be run from
 */
public class PlayMap {
	/**
	 * 	
	 * @param args the main arguments for the program
	 * that returns the selected elements to be printed
	 * out for the user
	 */
	public static void main(String[] args) {
		Map<Integer, Integer> integerMap = new HashMap<Integer, Integer>();
		integerMap.put(1, 1);
		integerMap.put(2, 2);
		
		Map<Integer, String> stringMap = new HashMap<Integer, String>();
		stringMap.put(1, "One");
		stringMap.put(1, "Two");
		
		Map<String, String> nameMap = new HashMap<String, String>();
		nameMap.put("FirstName", "Mark");
		nameMap.put("LastName", "Reha");
		
		System.out.printf("Name Map Tests: size is %d and is empty %b\n", nameMap.size(), nameMap.isEmpty());
		
		for(Map.Entry<String, String> m : nameMap.entrySet()) {
			System.out.printf("Key: %s Value: %s\n", m.getKey(), m.getValue());
		}
		
		integerMap.clear();
		stringMap.remove(1);
		stringMap.clear();
		nameMap.clear();
	}
}