/*
WAP to display square, cube, square root for the given integer type number
*/
import java.util.Scanner;

class SquareRoot {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter an integer number: ");
		int n = sc.nextInt();

		int square = n * n;
		int cube = n * n * n;
		double sqrt = Math.sqrt(n);

		System.out.println("Square of " + n + " is: " + square);
		System.out.println("Cube of " + n + " is: " + cube);
		System.out.println("Square Root of " + n + " is: " + sqrt);

		sc.close();
	}
}
