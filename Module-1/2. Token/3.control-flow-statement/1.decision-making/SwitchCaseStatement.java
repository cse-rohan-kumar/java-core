class SwitchCaseStatement {
	public static void main(String[] args) {
		System.out.println("start");
		int choice = 2;
		switch(choice) {
			case 1 : {
				System.out.println("statement-1");
			}
			break;
			case 2 : {
				System.out.println("statement-2");
			}
			break;
			case 3 : {
				System.out.println("statement-3");
			}
			break;
			default : {
				System.out.println("statement-4");
			}
		}
		System.out.println("end");
	}
}
