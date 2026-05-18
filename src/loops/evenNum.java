package loops;

public class evenNum {
public static void main(String[] args) {
	for(int a = 1; a <= 10; a++) {
		int num = a * 3;
		if(num % 2 == 0) {
			System.out.println(num);
		}
	}
}
}
 