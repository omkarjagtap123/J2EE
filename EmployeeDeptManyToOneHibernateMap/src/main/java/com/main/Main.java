package com.main;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.entity.Department;
import com.entity.Employee;
import com.util.Connection;

public class Main {

	public static void main(String[] args) {
		
		EntityManager entityManager = Connection.getEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
//		Employee emp = new Employee();
//		emp.setName("Virat");
//		emp.setEmail("virat@gmail.com");
//		emp.setSalary(4000000.0);
//		
//		Department dept = new Department();
//		dept.setDeptName("D1");
//		dept.setManager("M1");
//		
//		emp.setDept(dept);
		
//		Employee emp1 = new Employee();
//		emp1.setName("Rohit");
//		emp1.setEmail("rohit@gmail.com");
//		emp1.setSalary(340000.0);
//		
//		Department dept1 = entityManager.find(Department.class, 1);
//		emp1.setDept(dept1);
//		
//		entityTransaction.begin();
//		entityManager.persist(emp1);
//		entityManager.persist(dept1);
//		entityTransaction.commit();
		
//		Employee emp = new Employee();
//		emp.setName("Dhoni");
//		emp.setEmail("Dhoni@gmail.com");
//		emp.setSalary(8600000.0);
//		
//		Department dept = new Department();
//		dept.setDeptName("D2");
//		dept.setManager("M2");
//		
//		emp.setDept(dept);
//		entityTransaction.begin();
//		entityManager.persist(emp);
//		entityManager.persist(dept);
//		entityTransaction.commit();
		
		//Read the data
//		Employee e1= entityManager.find(Employee.class, 1);
//		System.out.println(e1);
//		
//		Employee e2= entityManager.find(Employee.class, 2);
//		System.out.println(e2);
		
		//update
//		Employee  emp = entityManager.find(Employee.class, 2);
//		emp.setName("Rohit Sharma");
//		entityTransaction.begin();
//		entityManager.merge(emp);
//		entityTransaction.commit();
		
		//delete
//		Employee e1 = entityManager.find(Employee.class, 1);
//		entityTransaction.begin();
//		entityManager.remove(e1);
//		entityTransaction.commit();
		
		
		
	}
}
