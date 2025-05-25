package jcf;
import java.util.*;

public class set {
	public static void main(String[] args) {
		// Set is an interface, and you cannot create an object
		// of an interface in Java. Instead, you should use a class 
		// that implements Set, such as HashSet, TreeSet, etc.
		Set<String> set = new HashSet<>();
		
		// this provides various methods to work with the set
		set.add("A");
		set.add("B");
		set.add("C");
		set.add("D");
		set.add("Update!");

		for(String s: set) {
			System.out.println(s);
		}
	}
}
