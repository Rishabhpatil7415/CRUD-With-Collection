import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EmployeDao empDao = new EmployeeDaoImpl();

		int number = -1;

		do {
			try {
				Scanner sc = new Scanner(System.in);
				System.out.println("**************");
				System.out.println("1.Insert");
				System.out.println("2.View");
				System.out.println("0.Exit");
				System.out.print("Enter your answer : ");
				number = sc.nextInt();

				switch (number) {

				case 1:

					List<Employee> elist = empDao.view();
					boolean isSame = false;

					System.out.print("Enter Employee ID: ");
					int id = sc.nextInt();

					// check if employee is already present
					for (Employee e : elist) {
						if (id == e.getId()) {
							System.out.println("Employee already present with this ID!!");
							isSame = true;
						}
						break;
					}

					if (!isSame) {
						System.out.print("Enter Employee Name: ");
						sc.nextLine();
						String empname = sc.nextLine();
						System.out.print("Enter Employee Salary: ");
						double salary = sc.nextDouble();
						System.out.print("Enter Employee Address: ");
						sc.nextLine();
						String address = sc.nextLine();
						System.out.print("Enter Employee Designation: ");
						String desg = sc.nextLine();
						System.out.print("Enter Employee Department: ");
						String department = sc.nextLine();
						System.out.print("Enter Employee Role: ");
						String role = sc.nextLine();
						Employee emp = new Employee(id, empname, salary, address, desg, department, role);

//						Employee emp = new Employee(id, empname, salary);
						empDao.addEmp(emp);
						break;

					} else {
						break;
					}

				case 2:
					System.out.println("====================================");
					boolean isEmpty = true;
					elist = empDao.view();

					// Sort by salary
					Collections.sort(elist, new Comparator<Employee>() {
						@Override
						public int compare(Employee e1, Employee e2) {
							return (int) (e1.getSalary() - e2.getSalary());
						}
					});

					for (Employee e : elist) {
						System.out.println("ID: " + e.getId() + "  Name: " + e.getEmpName() + "  Salary: "
								+ e.getSalary());
								//+ "  Address: " + e.getAddress() + "  Desg: " + e.getDesg()
								//+ "  Department: " + e.getDepartment() + "  Role: " + e.getRole());
						isEmpty = false;
					}

					if (isEmpty) {
						System.out.println("No Employee Data Available. Press 1 To Insert.");
					}
					System.out.println("====================================");
					break;
				}// Switch end here

				if (number == 0) {
					System.out.println("Thank You :) ");
					break;
				}

			} catch (Exception e) {
				// TODO Auto-generated catch block
				System.out.println(e);
				System.out.println("Enter Only Numbers!!");
			}

		} while (number != 0);
	}
}
