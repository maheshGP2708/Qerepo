package activities;

import java.util.*;

public class activity11 {
	public static void main(String[] args) {
		Map<Integer, String> colours = new HashMap<>();
		colours.put(1, "pink");
		colours.put(2, "brown");
		colours.put(3, "red");
		colours.put(4, "ligth pink");
		colours.put(5, "ligth brown");
		
		System.out.println("the original map :"+ colours);
		colours.remove(4);
		System.out.println("the original map :"+ colours);
	}
}
