package java8;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class optionals {
	public static void main(String[] args) {
		HashMap<String, Integer> marks = new HashMap<>();
		marks.put("Maths", 90);
		marks.put("Science", 80);	
		marks.put("English", 70);
		marks.put("History", 60);

		System.out.println(marks.get("Geo")); // null

		// Optional is a container object used to contain not-null objects.
		Optional<Integer> GeoMarks = Optional.ofNullable(marks.get("Geo"));
		System.out.println(GeoMarks); // Optional.empty
		if(GeoMarks.isPresent()) {
			System.out.println(GeoMarks.get());
		} 
		else {
			System.out.println("Geo marks not present"); // this runs 
		}
	}
}
