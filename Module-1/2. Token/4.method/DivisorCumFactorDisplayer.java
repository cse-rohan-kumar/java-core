/*
Write a java program to display the divisors or the factors for the given integer type number
*/

import java.util.Scanner;

class DivisorCumFactorDisplayer {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an integer number: ");
		int num = sc.nextInt();
		System.out.println("Divisors / Factors of " + num + " are:");
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				System.out.print(i + " ");
			}
		}
		sc.close();
	}
}



