/*PlaindromePrime or PlaindromeComposite*/

import java.util.Scanner;

class PlaindromePrimeComposite {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		// ---------- Palindrome Check ----------
		int temp = num;
		int rev = 0;

		while (temp > 0) {
			int digit = temp % 10;
			rev = rev * 10 + digit;
			temp = temp / 10;
		}

		if (rev == num) {
			System.out.println(num + " is a Palindrome Number");

			// ---------- Prime / Composite Check ----------
			if (num <= 1) {
				System.out.println(num + " is neither Prime nor Composite");
			} else {
				boolean isPrime = true;

				for (int i = 2; i <= num / 2; i++) {
					if (num % i == 0) {
						isPrime = false;
						break;
					}
				}

				if (isPrime) {
					System.out.println(num + " is a Palindrome Prime Number");
				} else {
					System.out.println(num + " is a Palindrome Composite Number");
				}
			}

		} else {
			System.out.println(num + " is NOT a Palindrome Number");
		}

		sc.close();
	}
}
