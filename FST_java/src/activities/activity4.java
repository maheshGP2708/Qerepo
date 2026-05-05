package activities;

public class activity4 {

	public static void main(String[] args) {
		change obj = new change();
		obj.insertion();

	}

}
class change {
	public void insertion() {
		int[] arr = { 4, 3, 2, 10, 12, 1, 5, 6 };

		for (int i = 0; i < arr.length; i++) {
			int j = i;

			while (j > 0 && arr[j] < arr[j - 1]) {

				int temp = arr[j];
				arr[j] = arr[j - 1];
				arr[j - 1] = temp;
				j--;
			}

		}

		for (int num : arr) {
			System.out.println(num);
		}
	}
}