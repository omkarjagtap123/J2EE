package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Demo {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgres");

		EntityManager em = emf.createEntityManager();

		EntityTransaction et = em.getTransaction();

//		Employee e = new Employee();
//		e.setId(11); 
//		e.setName("rahul");
//
//		e.setId(20);
//		e.setName("Virat");
//		
//		et.begin();
//		em.persist(e);
//		et.commit();
		
		
		//To find or read data
		Employee res = em.find(Employee.class, 11);
		//System.out.println(res.getId()+"  "+ res.getName()+" ");
		
		Employee res1 = em.find(Employee.class, 20);
		System.out.println(res1.getId()+"  "+ res1.getName()+" ");
		
		// To remove the row
		et.begin();
		if(res!=null)
		{
		em.remove(res);
		}
		else
		{
			System.out.println("Employee data does not exist");
		}
		et.commit();
		
		
	}
}
