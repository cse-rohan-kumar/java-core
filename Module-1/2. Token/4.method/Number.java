/*
WAP to check whether the given number is deficient, perfect, or abunadant
*/

class Number {
	public static void isDeficientPerfectAbundant(int n) {
		if(n > 0){
			int s = 0;
			for(int i =1;i<n;i++){
				if(n%i==0) {
					s=s+i;
				}
			}

			if(s<n){
				System.out.println(n+" is a Deficient Number");
			}
			if(s==n){
				System.out.println(n+" is a Perfect Number");
			}
			if(s>n){
				System.out.println(n+" is a Abundant Number");
			}
		}
		else{
			System.out.println("Invalid Number");
		}

	}
}

