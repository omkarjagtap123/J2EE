package com.main;

import java.time.LocalDate;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.entity.Passport;
import com.entity.Person;
import com.util.Connection;

public class PersonUser {

	public static void main(String[] args) {
		
		EntityManager em = Connection.getEntityManager();
		EntityTransaction et = em.getTransaction();
		
		

//		Passport passport = new Passport();
//		passport.setPassport_no("103");
//		passport.setAddress("Pune");
//		passport.setNo_of_travel("25");
//		
//		Person p = new Person();
//		p.setName("Ganpat");
//		p.setGender("male");
//		p.setDob(LocalDate.of(2003,07,14));
//		p.setEmail("ganu@gmail.com");
//		p.setContact("23552456689");
//		p.setPassport_no(passport);
//		
//		et.begin();
//		em.persist(p);
//		et.commit();
//		
//		Person p = em.find(Person.class, 1);
//		System.out.println(p);
//		
//		Passport passport = p.getPassport_no();
//		System.out.println(passport);
//		
//		p.setEmail("om@gmail.com");
//		passport.setNo_of_travel("6");
//		p.setPassport_no(passport);
//		
//		et.begin();
//		em.merge(p);
//		em.merge(passport);
//		et.commit();
		
		
		
	}
}
