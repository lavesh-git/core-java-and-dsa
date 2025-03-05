package jcf;
import java.util.List; 
import java.util.ArrayList;
// import java.util.*; // import all classes in java.util package

public class list {
	public static void main(String[] args) {
		// List is an interface, and you cannot create an object
		// of an interface in Java. Instead, you should use a class 
		// that implements List, such as ArrayList, LinkedList, etc.
		List<String> arr = new ArrayList<>();
		
		// Object is generic type that can store any type of data
		List<Object> arr3 = new ArrayList<>();

		// this is normal array
		int[] arr4 = {1,2,3,4}; // or char[]
		for (int i = 0; i < arr4.length; i++) {
			System.out.println(arr4[i]);	
		}

		// this provides various methods to work with the list
		List<Integer> arr2 = new ArrayList<>();
		arr2.add(1);
		arr2.add(2);
		arr2.add(3);
		arr2.add(4);
		arr2.add(5);

		for(int i = 0; i < arr2.size(); i++) {
			System.out.println(arr2.get(i));
		}

		
	}
	
}
