/*
WAP to design and develop the java application to achieve the business logic implementation of basic calculator
1.Addition
2.Subtraction
3.Multiplication
4.Division
5.exit
*/


import java.util.Scanner;
class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			if (choice >= 1 && choice <= 4) {
				System.out.print("Enter first number: ");
				int a = sc.nextInt();

				System.out.print("Enter second number: ");
				int b = sc.nextInt();

				switch (choice) {
					case 1:
						System.out.println("Addition = " + (a + b));
						break;

					case 2:
						System.out.println("Subtraction = " + (a - b));
						break;

					case 3:
						System.out.println("Multiplication = " + (a * b));
						break;

					case 4:
						if (b != 0)
							System.out.println("Division = " + (a / b));
						else
							System.out.println("Division by zero not allowed");
						break;
				}
			}
			else if (choice == 5) {
				System.out.println("Calculator Exited");
			}
			else {
				System.out.println("Invalid Choice");
			}

		} while (choice != 5);

		sc.close();
	}
}
