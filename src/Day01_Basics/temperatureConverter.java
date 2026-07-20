package Day01_Basics;
import java.util.Scanner;

public class temperatureConverter {
	public static void main (String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the temperature in celsius");
		double celsius = scan.nextDouble();
		double fahrenheit = (celsius*1.8) + 32;
		System.out.println(celsius + " degree celsius is equal to " + fahrenheit+ "fahrenheit");
		
	}

}
