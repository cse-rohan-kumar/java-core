/*
WAP to check whether the given number is prime or composite
2. WAP to display factorial of the given integer type number
*/

import java.util.Scanner;

class FactorialNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		int p=1;
		for(int i=1;i<=n;i++){
			p=p*i;
		}
		System.out.println(p);
    }
}