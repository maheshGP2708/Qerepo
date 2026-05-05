package activities;

public class activites2 {

	public static void main(String[] args) {
		
		
		arrs m = new arrs();
		m.addArr();
		
		

	}
}








class arrs {
	public void addArr() {
		int[] arr = { 10, 77, 10, 54, -11, 10 };
		int sum = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 10) {
				sum += arr[i];

			}
		}

		if (sum == 30) {
			System.out.println(true);
		} else {
			System.out.println(false);
		}
	}
}

