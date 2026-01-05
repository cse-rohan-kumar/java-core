/*
WAP to check whether the given number is special number(first add the digits and multiply the digits and make the sum whether matching with the number then it is a special number)
*/

import java.util.Scanner;

class SpecialNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		int temp = num;
		int sum = 0;
		int product = 1;

		while (temp > 0) {
			int digit = temp % 10;
			sum = sum + digit;
			product = product * digit;
			temp = temp / 10;
		}

		if (sum + product == num) {
			System.out.println(num + " is a Special Number");
		} else {
			System.out.println(num + " is NOT a Special Number");
		}

		sc.close();
	}
}

/*
1.WAP to check whether the given number is harshad number
2.WAP to check whether the given number is Neon Number
*/