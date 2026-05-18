package Inheritance;

public class Tiger extends Animal {

	public Tiger() {
		System.out.println("In Tiger Constructor");
	}

	@Override
	public void printName() {
		System.out.println("Tiger");
	
	}
	
	public void printColor() {
		System.out.println("Yellow Stripped ");
	

}
}
