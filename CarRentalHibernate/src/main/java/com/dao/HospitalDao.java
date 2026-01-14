package com.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.entity.Hospital;
import com.util.Connection;

public class HospitalDao {
	
	static EntityManager em = Connection.getEntityManager();
	static EntityTransaction et = em.getTransaction();
	
	public static void insertData(Hospital h)
	{
		et.begin();
		em.persist(h);
		et.commit();
		System.out.println("Hospital Data inserted successfully");
		
	}
}
