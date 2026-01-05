/*
WAP to design and develop the java application to achieve the business logic implementation of as follows:
1.Number displayer system
2.Character displayer system
*/

class NumberDisplayerSystem {
	public static void series(int s, int e) {
		if(s < e){
			System.out.println("Forward Series!");
			for(int i = s;i<=e;i++){
				System.out.print(i+" ");
			}
			System.out.println();
		}
		else if(s > e){
			System.out.println("Backward Series!");
			for(int i = s;i>=e;i--){
				System.out.print(i+" ");
			}
			System.out.println();
		}
		else{
			System.out.println("Invalid Series!");
		}
	}
}