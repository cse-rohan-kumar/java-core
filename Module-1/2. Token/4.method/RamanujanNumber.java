// WAP to check whether the given number is Ramanujan Number
//1729

import java.util.Scanner;

class RamanujanNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();

		int count = 0;

		for (int i = 1; i * i * i < n; i++) {
			for (int j = i + 1; j * j * j < n; j++) {
				if (i*i*i + j*j*j == n) {
					System.out.println(n + " = " + i + "^3 + " + j + "^3");
					count++;
				}
			}
		}

		if (count >= 2) {
			System.out.println(n + " is a Ramanujan Number");
		} else {
			System.out.println(n + " is NOT a Ramanujan Number");
		}

		sc.close();
	}
}
