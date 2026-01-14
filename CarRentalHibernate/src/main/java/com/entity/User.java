package com.entity;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.dao.CarDao;

public class User {

	public static void main(String[] args) {
		
		Car c = new Car() ;
//		c.setId(2);
//		c.setModel("fortuner");
//		c.setBrand("Toyota");
//		c.setPrice(50000000.0);
//		c.setRegisterDate(LocalDate.now());
//		
//		CarDao.insert(c);
		
	//	CarDao.findById(c, 1);
		
		
		Map<String, List<Car>> res = CarDao.groupByBrand();
		res.forEach((carbrand,carlist)->{
			System.out.println(carbrand);
			carlist.forEach(cars->System.out.println(cars));
		});
		
		
	}
}
