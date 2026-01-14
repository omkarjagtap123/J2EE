package com;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Demo {
public static void main(String[] args) {
	
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgres");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	try {
	byte[] image=Files.readAllBytes(Paths.get("C:\\Users\\OMKAR\\Downloads\\OmkarJagtapResume (1).pdf"));
	Image i = new Image();
	i.setId(3);
	i.setName("Self");
	i.setImage(image);
	et.begin();
	em.persist(i);
	et.commit();
	}
	catch(Exception e) {
		e.printStackTrace();
	}
}
}
