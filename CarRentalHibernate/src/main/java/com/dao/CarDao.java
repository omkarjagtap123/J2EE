package com.dao;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import com.entity.Car;
import com.util.Connection;

public class CarDao {

	static EntityManager em = Connection.getEntityManager();
	static EntityTransaction et = em.getTransaction();
	
	public static  void insert(Car c) 
	{
		
		et.begin();
		em.persist(c);
		et.commit();	
		System.out.println("Data inserted successfully..");
	}
	
	
	
	public static void findById(Car c,Integer id)
	{
		Car res=em.find(Car.class, id);
		System.out.println("Data fetch for Id : "+id);
		System.out.println(res);
	}
	
	public static void findByBrand(Car c,String brand)
	{
		Car res=em.find(Car.class, brand);
		System.out.println(res);
	}
	
	public static void findByPrice(Car c,Double price)
	{
		Car res=em.find(Car.class, price);
		System.out.println("Data fetch for price : "+price);
		System.out.println(res);
		
	}
	
	public static void deleteById(Car c,Integer id)
	{
		et.begin();
		Query query = em.createQuery("delete from Car c where c.id=?1");
		query.setParameter(1, id);
		query.executeUpdate();
		System.out.println("Data deleted for id "+id +" successfully");
	}
	
	public static void deleteByModel(Car c,String model)
	{
		et.begin();
		Query query = em.createQuery("delete from Car c where c.id=?1");
		query.setParameter(1, model);
		query.executeUpdate();
		System.out.println("Data deleted for id "+model +" successfully");

	}
	
	public static void deleteByPrice(Car c,Double price)
	{
		et.begin();
		Query query = em.createQuery("delete from Car c where c.id=?1");
		query.setParameter(1, price);
		query.executeUpdate();
		System.out.println("Data deleted for id "+price +" successfully");

	}
	
	public static void updateById(Car c,Integer id,Double price)
	{
		et.begin();
		Query q1 = em.createQuery("update Car c set c.price=?1 where p.id=?2");
		q1.setParameter(1, price);
		q1.setParameter(2, id);
		q1.executeUpdate();
		et.commit();
		System.out.println("Data updated by id successfully ");
		
	}
	
	public static void updateByBrand(Car c,String brand,Double price)
	{
		et.begin();
		Query q1 = em.createQuery("update Car c set c.price=?1 where p.id=?2");
		q1.setParameter(1, price);
		q1.setParameter(2, brand);
		q1.executeUpdate();
		et.commit();
		System.out.println("Data updated by brand successfully ");	
	}
	
	public static void updateByPrice(Car c,Double price1,Double price2)
	{
		et.begin();
		Query q1 = em.createQuery("update Car c set c.price=?1 where p.id=?2");
		q1.setParameter(1, price2);
		q1.setParameter(2, price1);
		q1.executeUpdate();
		et.commit();
		System.out.println("Data updated by price successfully ");
	}
	
	public static List<Car>  findAll()
	{
		Query query = em.createQuery("select c from Car c");
		return  query.getResultList();
	}
	
	public static Map<String,List<Car>> groupByBrand()
	{
		return findAll().stream().collect(Collectors.groupingBy(Car::getBrand));
	}
}
