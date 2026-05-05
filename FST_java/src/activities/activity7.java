package activities;

public class activity7 {
	public static void main(String[] args) {

		MountainBike mb = new MountainBike(3, 0, 25);
		System.out.println(mb.bicycleDesc());
		mb.speedUp(20);
		mb.applyBrake(5);

	}

}

interface bicycleParts {
	int tyers = 2;
	int maxSpeed = 30;

}

interface bicycleOperations {
	public void speedup(int increment);

	public void applyBreak(int decrement);
}

class bicycle implements bicycleParts ,bicycleOperations {
	//class properties initialized by constructor
	int gears;
	int currentSpeed;
	
	public bicycle(int gears,int currentSpeed) {
		this.gears=gears;
		this.currentSpeed=currentSpeed;
	}

	public String bicycleDesc() {
		    return("No of gears are "+ gears + "\nSpeed of bicycle is " + maxSpeed);
		
	}
	//abstarct implements
	public void speedUp(int increment) {
		currentSpeed+=increment;
		System.out.println("curent speed :"+currentSpeed);
	}
	
	public void applybrake(int decrement) {
		currentSpeed-=decrement;
		System.out.println("curent speed :"+currentSpeed);
	}
	
	

}seats

class mountainBike(
int greas,
int currentSpeed,
int seatHeihtggg)
{
	super(gears,currenetSpeed)
	this.seatHeihth=seatHeigt;interface BicycleParts {
	    public int tyres = 2;
	    public int maxSpeed = 25;
	}

	interface BicycleOperations {
	    public void applyBrake(int decrement);
	    public void speedUp(int increment);
	}

	//Base class 
	class Bicycle implements BicycleParts, BicycleOperations {

	    public int gears;
	    public int currentSpeed;

	    //the Bicycle class has one constructor
	    public Bicycle(int gears, int currentSpeed) {
	        this.gears = gears;
	        this.currentSpeed = currentSpeed;
	    }

	    //Bicycle class has three methods
	    public void applyBrake(int decrement) {
	        currentSpeed -= decrement;
	        System.out.println("Current speed: " + currentSpeed);
	    }

	    public void speedUp(int increment) {
	        currentSpeed += increment;
	        System.out.println("Current speed: " + currentSpeed);
	    }

	    //Method to print info of Bicycle
	    public String bicycleDesc() {
	        return("No of gears are "+ gears + "\nSpeed of bicycle is " + maxSpeed);
	    }
	}

	//Derived class
	class MountainBike extends Bicycle {

	    //The MountainBike subclass adds one more field
	    public int seatHeight;

	    //The MountainBike subclass has one constructor
	    public MountainBike(int gears, int currentSpeed, int startHeight) {
	        //Invoking base-class(Bicycle) constructor
	        super(gears, currentSpeed);
	        seatHeight = startHeight;
	    }

	    // the MountainBike subclass adds one more method
	    public void setHeight(int newValue) {
	        seatHeight = newValue;
	    }

	    public String bicycleDesc() {
	        return (super.bicycleDesc()+ "\nSeat height is " + seatHeight);
	    }  
	}

	// Driver class

@overide
public void bicycleDec() {
	System.out.println();
}
;