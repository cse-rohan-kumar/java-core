import java.util.Scanner;
class JavaApplication {

	static CirudOperations s = null;
	static Scanner sc = new Scanner(System.in);
	public static void execution() {

/*Student.java*/
		// Student.city = "Jalandhar";
		// Student.state = "Punjab";
		// Student.country = "India";

		// Student student1 = new Student();
		// System.out.println("student1: "+student1);
		// student1.id = 1;
		// student1.name = "Priti";
		// student1.mailId = "priti@gmail.com";
		// student1.contactNumber = 9876543211l;
		// student1.displayStudentDetails();

		// Student student2 = new Student();
		// System.out.println("student2: "+student2);
		// student2.id = 2;
		// student2.name = "Kirti";
		// student2.mailId = "kirti@gmail.com";
		// student2.contactNumber = 4876543211l;
		// student2.displayStudentDetails();


/*Employee.java*/
		// Employee e1 = new Employee();
		// e1.id = 101;
		// e1.name = "Amit";
		// e1.mailId = "amit@gmail.com";
		// e1.contactNo = 9876543210L;
		// e1.company = "TCS";
		// e1.department = "IT";
		// e1.designation = "Developer";
		// e1.salary = 50000;
		// e1.city = "Patna";
		// e1.country = "India";

		// // -------- Employee 2 --------
		// Employee e2 = new Employee();
		// e2.id = 102;
		// e2.name = "Riya";
		// e2.mailId = "riya@gmail.com";
		// e2.company = "Infosys";
		// e2.department = "HR";
		// e2.designation = "HR Executive";
		// e2.salary = 45000;
		// e2.city = "Delhi";
		// e2.country = "India";

		// // ---- Calling methods for Employee 1 ----
		// e1.entry();
		// e1.login();
		// e1.task();
		// e1.meeting();
		// e1.update();
		// e1.shortBreak();
		// e1.reverseKT();
		// e1.longBreak();
		// e1.logout();
		// e1.exit();
		// e1.displayEmployeeDetails();


/*Members.java*/
		// System.out.println(Members.sv);
		// Members.sm();

		// Members members = new Members();

		// System.out.println(members.nsv);
		// members.nsm();


/*CirudOperation*/


		int choice;

		do {
			System.out.println("\n--- CIRUD OPERATIONS ---");
			System.out.println("1. Create Student");
			System.out.println("2. Insert Student");
			System.out.println("3. Read Student");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");

			choice = sc.nextInt();

			switch (choice) {

				case 1: // Create
					s = new CirudOperations();
					System.out.println("Student object created");
					break;

				case 2: // Insert
					if (s != null) {
						System.out.print("Enter ID: ");
						s.id = sc.nextInt();

						System.out.print("Enter Name: ");
						s.name = sc.next();

						System.out.print("Enter Age: ");
						s.age = sc.nextInt();

						System.out.print("Enter Course: ");
						s.course = sc.next();

						System.out.println("Student details inserted");
					} else {
						System.out.println("Create student first");
					}
					break;

				case 3: // Read
					if (s != null)
						s.display();
					else
						System.out.println("No student record found");
					break;

				case 4: // Update
					if (s != null) {
						System.out.print("Enter new course: ");
						s.course = sc.next();
						System.out.println("Student record updated");
					} else {
						System.out.println("No student to update");
					}
					break;

				case 5: // Delete
					s = null;
					System.out.println("Student record deleted");
					break;

				case 6:
					System.out.println("Exiting application...");
					break;

				default:
					System.out.println("Invalid choice");
			}

		} while (choice != 6);
	}
}