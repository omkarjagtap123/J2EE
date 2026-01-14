package singleTonDesignPattern;

public class EmployeeDriver {

	public static void main(String[] args) {


		Employee e1 = Employee.getEmployee();
		System.out.println(e1);
		
		Employee e2 = Employee.getEmployee();
		System.out.println(e2);

	}

}
