package activities;

public class car {

	String color;
	String transmission;
	int make;
	int tyres;
	int doors;

	public car(int tyres, int doors) {
		this.tyres = 4;
		this.doors = 4;

	}

}

public void displayCharacteristics(String colour, String transmission, int make, int tyres, int doors) {
		System.out.println("the color of the car is" + this.color);
		System.out.println("the transmission of the car is" + this.transmission);
		System.out.println("the making of the car is " + this.make);
		System.out.println("the tyres of the car is " + this.tyres);
		System.out.println("the doors of the car is" + this.doors);
	}

public void acclerater() {
		System.out.println("the car is accelrating");
	}

public void breakres(){
		System.out.println("the car is applying break");
	}
