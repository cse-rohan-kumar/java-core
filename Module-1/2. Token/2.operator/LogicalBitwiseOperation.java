class LogicalBitwiseOperation {
	public static void main(String[] args) {

		int i = 10;
		int j = 5;

		System.out.println("i = " + i);
		System.out.println("j = " + j);

		// ---------- Logical Operators ----------
		System.out.println("\nLogical Operators:");
		System.out.println("(i > j) && (i != j) : " + ((i > j) && (i != j)));
		System.out.println("(i < j) || (i == j) : " + ((i < j) || (i == j)));
		System.out.println("!(i > j) : " + (!(i > j)));

		// ---------- Bitwise Operators ----------
		System.out.println("\nBitwise Operators:");
		System.out.println("i & j  : " + (i & j));
		System.out.println("i | j  : " + (i | j));
		System.out.println("i ^ j  : " + (i ^ j));
		System.out.println("~i     : " + (~i));
		System.out.println("i << 1 : " + (i << 1));
		System.out.println("i >> 1 : " + (i >> 1));
	}
}
