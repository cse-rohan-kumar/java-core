/*
1.WAP to check whether the given number is harshad number
2.WAP to check whether the given number is Neon Number
*/

import java.util.Scanner;

class NumberCheck {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		// ---------- Harshad Number Check ----------
		int temp = num;
		int sum = 0;

		while (temp > 0) {
			int digit = temp % 10;
			sum = sum + digit;
			temp = temp / 10;
		}

		if (num % sum == 0) {
			System.out.println(num + " is a Harshad Number");
		} else {
			System.out.println(num + " is NOT a Harshad Number");
		}

		// ---------- Neon Number Check ----------
		int square = num * num;
		int sqSum = 0;

		while (square > 0) {
			int digit = square % 10;
			sqSum = sqSum + digit;
			square = square / 10;
		}

		if (sqSum == num) {
			System.out.println(num + " is a Neon Number");
		} else {
			System.out.println(num + " is NOT a Neon Number");
		}

		sc.close();
	}
}
