package com.main;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.entity.Student;
import com.entity.Subject;
import com.util.Connection;

public class Main {

	public static void main(String[] args) {
		
			EntityManager entityManager = Connection.getEntityManager();
			EntityTransaction entityTransaction = entityManager.getTransaction();
			
//			Student s1 = new Student();
//			s1.setSid(12);
//			s1.setName("Vignesh");
//			s1.setAge(24);
//			
//			Subject sub1 = new Subject();
//			sub1.setSubid(22);
//			sub1.setName("Sql");
//			sub1.setNoofdays(40);
			
//			Student s1 = new Student();
//			s1.setSid(13);
//			s1.setName("Hari");
//			s1.setAge(29);
//			Subject sub1 = entityManager.find(Subject.class, 22);
//			
//			List<Subject> li = new ArrayList<Subject>();
//			li.add(sub1);
//			
//			s1.setSubject(li);
//			
//			entityTransaction.begin();
//			entityManager.persist(s1);
//			entityManager.persist(sub1);
//			entityTransaction.commit();
			
			Student s = entityManager.find(Student.class, 11);
			System.out.println(s);
			
			Subject sub = entityManager.find(Subject.class, 22);
			System.out.println(sub);
			 
			
	}
}
