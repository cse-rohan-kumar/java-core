import java.util.Scanner;

class PrimeOrComposite {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();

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
				System.out.println(num + " is a Prime Number");
			} else {
				System.out.println(num + " is a Composite Number");
			}
		}

		sc.close();
	}
}
