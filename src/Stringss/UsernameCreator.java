package Stringss;
import java.util.Scanner;


public class UsernameCreator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter Year of Birth: ");
        int year = sc.nextInt();

      
        String p1 = lastName.substring(0, 1).toUpperCase(); // First letter of last name
        String p2 = firstName.length() >= 4 ? firstName.substring(0, 4) : firstName; // First 4 letters of first name
        int p3 = 1990 - year; // 2080 - year

        String username = p1 + p2 + p3;

        System.out.println("Generated Username: " + username);
    }
}
