package org;

import java.util.List;

import javax.management.Query;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class User {
public static void main(String[] args) {
	
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgres");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	//inset records
//	Student s = new Student();
//	s.setId(1);
//	s.setName("Miller");
//	s.setGender("Female");
//	s.setDept("ECE");
//			
//	et.begin();
//	em.persist(s);
//	et.commit();
	
	//find 
//	Student s1 = em.find(Student.class, 1);
//	System.out.println("s_id: "+s1.getId()+" s_name: "+s1.getName()+" s_gender: "
//	+s1.getGender()+ " s_dept: "+s1.getDept());
//	
	//update row
//	s1.setGender("Male");
//	et.begin();
//	em.merge(s1);
//	et.commit();
	
//	Student s1 = new Student();
//	s1.setId(2);
//	s1.setName("Adam");
//	s1.setGender("Male");
//	s1.setDept("CS");
//			
//	et.begin();
//	em.persist(s1);
//	et.commit();
	
	//==================
	//SQL => createNativeQuery
//	Query query =  em.createNativeQuery("Select * from student_info");
//	List list =  query).getResultList();
//	System.out.println(list);
//	
//	list.forEach(i->System.out.println(i));

	//JPQL => createQuery
	 Object query =  em.createQuery("Select s from Student s");
	List<Student> list =   ((javax.persistence.Query) query).getResultList();
	list.forEach(i->System.out.println(i));
	
	
}
}
