package TASK1;

class EMPLOYEE {
	int employeeid;
	String name;
	double salary;
	
	static int count=0;
	
	EMPLOYEE(int employeeid,String name,double salary)
	{
		this.employeeid = employeeid;
		this.name=name;
		this.salary=salary;
		count++;
	}
	 void displayEmployee() {
	        System.out.println("Employee ID: " + employeeid);
	        System.out.println("Name: " + name);
	        System.out.println("Salary: " + salary);
	        System.out.println();
	    }
	 static void displayEmployeeCount() {
	        System.out.println("Total Employees: " + count);
	    }

	public static void main(String[] args) 
	{
		 EMPLOYEE e1 = new EMPLOYEE(101, "Alice", 50000.0);
	     EMPLOYEE e2 = new EMPLOYEE(102, "Bob", 60000.0);
	     EMPLOYEE e3 = new EMPLOYEE(103, "Charlie", 55000.0);

	        e1.displayEmployee();
	        e2.displayEmployee();
	        e3.displayEmployee();

	        EMPLOYEE.displayEmployeeCount();
		

	}

}
