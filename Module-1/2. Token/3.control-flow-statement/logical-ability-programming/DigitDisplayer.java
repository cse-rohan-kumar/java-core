/*WAP to display all the digits from the given integer type number*/
class DigitDisplayer {
	public static void main(String[] args) {
		int n = 12345;
		int r = 0;
		for(int  t = n;t!=0;t = t/10){
			r =t%10;
			System.out.println(r);
		}
	}
}

/*WAP to design and develop java application to achieve the business logic implementation as follows
 1.Autobiographical Number
 2.Spy Number
 3.Beautiful Number
 4.Super Number
 */