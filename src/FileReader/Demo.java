package FileReader;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Demo {
	
	public static void main(String[] args) throws FileNotFoundException {
		Demo d = new Demo();
		d.anything();
	}
	
	public void anything() throws FileNotFoundException {
		Demo d = new Demo();
		d.something();
		
	}
	
	public void something() throws FileNotFoundException {
		
		FileReader reader = new FileReader("abc.txt");
	}

}
