/*WAP to design and develop the java application to achieve the business logic implementation of as follows: 
1.Number Verifier System
2.Character Verifier System
*/
class NumberVerifierSystem {
	public static void main(String[] args) {
		int n = 3;
		if((n < 0) && (n % 2==0)){
			System.out.println(n +" is a Negative and Even Number" );
		}
		if((n < 0) && (n % 2!=0)){
			System.out.println(n +" is a Negative and Odd Number" );
		}
		if((n == 0) && (n % 2==0) && (n/2==0)){
			System.out.println(n +" is a Neutral Number" );
		}
		if((n>0) && (n%2==0)){
			System.out.println(n+" is a Positive and Even Number");
		}
		if((n>0) && (n%2!=0)){
			System.out.println(n+" is a Positive and Odd Number");
		}
	}
}