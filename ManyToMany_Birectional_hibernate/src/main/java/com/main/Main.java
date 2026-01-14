package com.main;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.entity.Student;
import com.entity.Subject;
import com.util.Connection;

public class Main {

	public static void main(String[] args) {
		
		EntityManager em = Connection.getEntityManager();
		EntityTransaction et = em.getTransaction();
/*		
 *TO insert data
		Student s1 = new Student();
		s1.setSid(1);
		s1.setName("Allen");
		s1.setGender("Male");
		
		Student s2 = new Student();
		s2.setSid(2);
		s2.setName("Shreya");
		s2.setGender("Female");
		
		Subject sub1 = new Subject();
		sub1.setSubid(100);
		sub1.setSname("Core Java");
		sub1.setNo_of_days(145L);
		List l1= List.of(s1);
		sub1.setStudent(l1);
		
		
		Subject sub2 = new Subject();
		sub2.setSubid(200);
		sub2.setSname("J2EE");
		sub2.setNo_of_days(200L);
		List l2= List.of(s1);
		sub2.setStudent(l2);
		
		Subject sub3 = new Subject();
		sub3.setSubid(300);
		sub3.setSname("SQL");
		sub3.setNo_of_days(30L);
		List l3= List.of(s2);
		sub2.setStudent(l3);
		
		List list = List.of(sub1,sub2,sub3);
		s1.setSubject(list);
		
		s2.setSubject(list);
		
		et.begin();
		em.persist(s1);
		em.persist(s2);
		em.persist(sub1);
		em.persist(sub2);
		em.persist(sub3);
		et.commit();
*/		
		//To read
//		Subject res = em.find(Subject.class, 200);
//		System.out.println(res);
		
		//To update 
//		Student res1 = em.find(Student.class, 1);
//		System.out.println(res1);
//		
//		res1.setName("Aman");
//		et.begin();
//		em.merge(res1);
//		et.commit();
		
		Student res2 = em.find(Student.class, 2);
		System.out.println(res2);
		et.begin();
		em.remove(res2);
		et.commit();
		
		
	}
}
