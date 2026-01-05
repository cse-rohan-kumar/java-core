import java.util.Scanner;
class JavaApplication {
	public static void execution() {
		// ArithmeticOperation.addition(1,2);
		// ArithmeticOperation.addition(3,4);
		// ArithmeticOperation.addition(5,6);
		// ArithmeticOperation.addition(7,8);
		// NumberDisplayerSystem.series(1, 5);   // Forward series
		// NumberDisplayerSystem.series(-5, 5);  // Backward series
		Scanner scanner =  new Scanner(System.in);
		System.out.println("Enter the Starting Point of Integer type : ");
		int s = scanner.nextInt();
		System.out.println("Enter the Ending Point of Integer type : ");
		int e = scanner.nextInt();
		NumberDisplayerSystem.series(s,e);
	}
}

