/*Disarium*/

import java.util.Scanner;

class DisariumNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		// Count digits
		int temp = num;
		int digits = 0;
		while (temp > 0) {
			digits++;
			temp = temp / 10;
		}

		// Calculate sum
		temp = num;
		int sum = 0;

		while (temp > 0) {
			int digit = temp % 10;
			sum = sum + (int) Math.pow(digit, digits);
			digits--;
			temp = temp / 10;
		}

		if (sum == num) {
			System.out.println(num + " is a Disarium Number");
		} else {
			System.out.println(num + " is NOT a Disarium Number");
		}

		sc.close();
	}
}
