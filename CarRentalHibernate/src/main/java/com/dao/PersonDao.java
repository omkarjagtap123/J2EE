package com.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.entity.Hospital;
import com.entity.Passport;
import com.entity.Person;
import com.util.Connection;

public class PersonDao {

	static EntityManager em = Connection.getEntityManager();
	static EntityTransaction et = em.getTransaction();
	
	public static void insertPersonData(Person p)
	{
		et.begin();
		em.persist(p);
		et.commit();
		System.out.println("Person Data inserted successfully");
	}
	
	public static void insertPassposrtData(Passport p)
	{
		et.begin();
		em.persist(p);
		et.commit();
		System.out.println("Passport Data inserted successfully");
	}
}
