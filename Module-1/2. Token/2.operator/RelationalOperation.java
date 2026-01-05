class RelationalOperation {
	public static void main(String[] args) {
		int i = 10;
		System.out.println("Content of i is : "+i);

		int j = 5;
		System.out.println("Content of j is : "+j);

		boolean c = i > j;
		System.out.println("Is "+i+" > "+j+" : "+c);

		boolean c2 = i < j;
		System.out.println("Is " + i + " < " + j + " : " + c2);

		boolean c3 = i == j;
		System.out.println("Is " + i + " == " + j + " : " + c3);

		boolean c4 = i != j;
		System.out.println("Is " + i + " != " + j + " : " + c4);

		boolean c5 = i >= j;
		System.out.println("Is " + i + " >= " + j + " : " + c5);

		boolean c6 = i <= j;
		System.out.println("Is " + i + " <= " + j + " : " + c6);

	}
}