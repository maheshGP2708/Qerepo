package activities;
import java.util.*;
public class activity13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		List<Integer> arr= new ArrayList<>();
		
		//create random object
		Random random = new Random();
		//create list of numbers
		System.out.println("enter the numbers(non-number to stop:)");
		while(sc.hasNextInt()) {
			arr.add(sc.nextInt());
		}
		sc.close();
		int randIndex = random.nextInt(arr.size());
		System.out.println(""+arr);
		System.out.println(""+randIndex);
		System.out.println(""+arr.get(randIndex));
	}

}
