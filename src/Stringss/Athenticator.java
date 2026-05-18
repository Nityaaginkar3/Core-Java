package Stringss;
import java.util.Scanner;
public class Athenticator {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter username and password: ");
		String username = sc.nextLine();
		String password = sc.nextLine();
		
		if((username.equals("nityaaginkar1@gmail.com")) && (password.equals("nitya@123"))){
			System.out.println("Login Successful");
		}else if(!(username.equals("nityaaginkar1@gmail.com")) && (!password.equals("nitya@123"))) {
			
		}
		else {
			if(!username.equals("nityaaginkar1@gmail.com")){
				System.out.println("Invalid username");
			}else if(!password.equals("nitya@123")) {
				System.out.println("Invalid password");
			}
		}
		}
	}
		


