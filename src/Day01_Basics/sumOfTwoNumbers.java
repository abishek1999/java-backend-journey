package Day01_Basics;
import java.util.Scanner;

public class sumOfTwoNumbers {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the first number");
		int a = scan.nextInt();
		System.out.println("Enter the scond number");
		int b  = scan.nextInt();
		int c = a + b;
		System.out.println("The sum of two numbers are "+c);
		
	}

}
