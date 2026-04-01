import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Scanner;

public class Employee {
	
	int empId;
	String empName;
	double salary;
	
	private Employee(int empId, String empName, double salary) {
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
	}
	
	public int getempId() {
		return empId;
	}
	public String getempName() {
		return empName;
	}
	public double getsalary() {
		return salary;
	}
	
	public static void main(String[] args) {
		
		
		ArrayList<Employee> empDetails = new ArrayList<Employee>();
		Scanner sc = new Scanner(System.in);
		String number;
		do {
			System.out.println("1.Insert");
			System.out.println("2.View");
			System.out.println("3.Delete");
			System.out.println("4.Update");
			System.out.print("Enter your choice : ");
			number = sc.nextInt();
			
			switch(number) {
			case Insert: 
				System.out.print("Enter Employee ID: ");
				int eId = sc.nextInt();
				System.out.print("Enter Employee Name: ");
				sc.nextLine();
				String eName = sc.nextLine();
				System.out.print("Enter Employee Salary: ");
				double eSalary = sc.nextDouble();
				
				empDetails.add(new Employee(eId, eName, eSalary));
				break;
				
			case view:
				
				System.out.println("===================================");
				Iterator<Employee> it = empDetails.iterator();
				while(it.hasNext()) {
					Employee e = it.next();
					System.out.println(e);
				}
				System.out.println("===================================");
				break;
				
			case Delete:
				boolean found = false;
				System.out.println("Enter the Employee ID to delete: ");
				int empid= sc.nextInt();
				System.out.println("===================================");
				it = empDetails.iterator();
//				System.out.println(empDetails);
				while(it.hasNext()) {
					Employee e = it.next();
					if(e.getempId() == empid) {
						it.remove();
						found = true;
					}
				}
				if(!found) {
					System.out.println("No Employee Data");
				}
				else {
					System.out.println("Deleted Sucessfully");
				}
				System.out.println("===================================");
				break;
				
			case update :
				found = false;
				System.out.println("Enter the Employee ID to Update: ");
				empid= sc.nextInt();
				System.out.println("===================================");
				ListIterator<Employee>li = empDetails.listIterator();
//				System.out.println(empDetails);
				while(li.hasNext()) {
					Employee e = li.next();
					if(e.getempId() == empid) {
						System.out.println("Enter the new Name : ");
						sc.nextLine();
						eName = sc.nextLine();
						System.out.println("Enter the new Salary : ");
						eSalary = sc.nextDouble();
						li.set(new Employee(empid, eName, eSalary));
						found = true;
					}
				}
				if(!found) {
					System.out.println("No Employee Data");
				}
				else {
					System.out.println("Updated Sucessfully");
				}
				System.out.println("===================================");
				break;
			
			}

		}while(number != 0);
	}
}
