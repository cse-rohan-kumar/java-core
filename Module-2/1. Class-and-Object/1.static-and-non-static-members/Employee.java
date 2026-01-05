/*WAP tp create a class by the name employee and declare the following variables and methods:
id, name, mail id, contact no., adhaar no., pan no.,dob, age, gender, marital status, company ,branch , department,
reporting manager, designation, salary, role, incentive, uan, year of experience, city, state, country

methods: displayEmployeedetails, entry, login, shortbreak, task, update, meeting, reversekt, longbreak, logout , exit
Write a java program to create a class by the name java application and create 4 employees class type objects 
then initialize all the variables and call all the methods.
*/


class Employee {

	// ---------- Variables ----------
	int id, age, yearOfExperience;
	long contactNo, adhaarNo;
	String name, mailId, panNo, dob, gender, maritalStatus;
	String company, branch, department, reportingManager, designation;
	double salary, incentive;
	String role, uan, city, state, country;

	// ---------- Methods ----------w
	void entry() {
		System.out.println(name + " entered the office");
	}

	void login() {
		System.out.println(name + " logged in");
	}

	void shortBreak() {
		System.out.println(name + " is on short break");
	}

	void task() {
		System.out.println(name + " is doing assigned task");
	}

	void meeting() {
		System.out.println(name + " is attending meeting");
	}

	void update() {
		System.out.println(name + " updated the work status");
	}

	void reverseKT() {
		System.out.println(name + " is giving reverse KT");
	}

	void longBreak() {
		System.out.println(name + " is on long break");
	}

	void logout() {
		System.out.println(name + " logged out");
	}

	void exit() {
		System.out.println(name + " exited the office");
	}

	void displayEmployeeDetails() {
		System.out.println("\n--- Employee Details ---");
		System.out.println("ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Email: " + mailId);
		System.out.println("Contact: " + contactNo);
		System.out.println("Company: " + company);
		System.out.println("Department: " + department);
		System.out.println("Designation: " + designation);
		System.out.println("Salary: " + salary);
		System.out.println("City: " + city);
		System.out.println("Country: " + country);
	}
}
