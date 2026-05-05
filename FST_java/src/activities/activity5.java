package activities;

public class activity5 {
	public static void main(String[] args) {
		myBook obj = new myBook() ;
		obj.setTitle("atomic habits");
		System.out.println(obj.getTitle());
		
	}
}

abstract class books {
	String title;

	abstract void setTitle(String title);

	String getTitle() {
		return title;
	}

}

class myBook extends books {
	public void setTitle(String title) {
		this.title = title;
	}

	public String getTitle() {
		return this.title;
	}
}
