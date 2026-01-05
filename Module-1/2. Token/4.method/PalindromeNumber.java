/*
Palindrome Number
*/
import java.util.Scanner;

class PalindromeNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		int temp = num;
		int rev = 0;

		while (temp > 0) {
			int digit = temp % 10;
			rev = rev * 10 + digit;
			temp = temp / 10;
		}

		if (rev == num) {
			System.out.println(num + " is a Palindrome Number");
		} else {
			System.out.println(num + " is NOT a Palindrome Number");
		}

		sc.close();
	}
}
