package com.main;

import com.dao.CarDao;
import com.dao.HospitalDao;
import com.entity.Hospital;

public class HospitalUser {

	public static void main(String[] args) {
		
		Hospital h = new Hospital();
		h.setName("Omkar Hospital");
		h.setEmail("omkar@gmail.com");
		h.setMobile_no("9356407740");
		h.setLoc("Ahilyanagar");
		h.setNoOfDoctors("10");
		
		HospitalDao.insertData(h);
		
		
	}
}
