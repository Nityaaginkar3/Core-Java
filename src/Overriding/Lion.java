package Overriding;

public class Lion extends Animal{
	
	public Lion() {
		this(23);
	}
	
	public Lion(int a) {
		System.out.println("a in constructor is : " + a);
	}
	
	public int number = 123;

	@Override
	public void printName() {
		System.out.println("Print name - Lion");
		super.printName();
	}
	
	public void something() {
		System.out.println("Something Method");
		System.out.println(this.number);
		this.printColor();
		this.printName();
		
		
	}
	
	public void printColor() {
		System.out.println("Yellow black stripped ");
	}

}
