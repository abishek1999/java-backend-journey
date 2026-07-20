package Day01_Basics;
import java.util.Scanner;

public class swapTwoNumberas {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the first number :");
		int a = scan.nextInt();
		System.out.println("Enter the second number :");
		int b = scan.nextInt();
		
		int temp = a;
		a = b;
		b = temp;
		System.out.println(a +""+b);
		//System.out.println(b);
		
		
	}

}
