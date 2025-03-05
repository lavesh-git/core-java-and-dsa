package jcf;
import java.util.*;

public class maps {
	public static void main(String[] args) {
		// Map is an interface, and HashMap is a class that implements Map
		// You cannot create an object of an interface in Java. 
		// Instead, you should use a class that implements Map eg: HashMap, TreeMap, etc.
		Map<String, String> map = new HashMap<>();

		// this is also possible
		HashMap<String, Integer> marks = new HashMap<>();
		marks.put("Maths", 90);
		marks.put("Science", 80);	
		marks.put("English", 70);
		marks.put("History", 60);

		for(Map.Entry<String, Integer> entry: marks.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

	}

		
}
