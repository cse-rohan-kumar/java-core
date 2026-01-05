/*
1. WAP to check whether the given number is armstrong or not
2. WAP to dcheck whether the given number is strong number or not
*/

import java.util.Scanner;

class ArmstrongStrong {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		// ---------- Armstrong Number ----------
		int temp1 = num;
		int sumArm = 0;
		int digits = 0;

		// count digits
		int t = num;
		while (t > 0) {
			digits++;
			t = t / 10;
		}

		while (temp1 > 0) {
			int digit = temp1 % 10;
			sumArm = sumArm + (int) Math.pow(digit, digits);
			temp1 = temp1 / 10;
		}

		if (sumArm == num) {
			System.out.println(num + " is an Armstrong Number");
		} else {
			System.out.println(num + " is NOT an Armstrong Number");
		}

		// ---------- Strong Number ----------
		int temp2 = num;
		int sumStrong = 0;

		while (temp2 > 0) {
			int digit = temp2 % 10;
			int fact = 1;

			for (int i = 1; i <= digit; i++) {
				fact = fact * i;
			}

			sumStrong = sumStrong + fact;
			temp2 = temp2 / 10;
		}

		if (sumStrong == num) {
			System.out.println(num + " is a Strong Number");
		} else {
			System.out.println(num + " is NOT a Strong Number");
		}

		sc.close();
	}
}
