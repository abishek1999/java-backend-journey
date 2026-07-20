package Day01_Basics;
import java.util.Scanner;
public class areaOfCircle {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the radius of circle: ");
		double radius = scan.nextDouble();
		double area = Math.PI *radius*radius;
		System.out.printf("The area of the circle is %.2f", area);
		
		
	}

}
