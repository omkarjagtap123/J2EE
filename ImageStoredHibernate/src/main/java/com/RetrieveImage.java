package com;

import java.nio.file.Files;
import java.nio.file.Paths;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class RetrieveImage {
public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgres");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	Image i = em.find(Image.class, 3);
	byte[] a = i.getImage();
	try {
		Files.write(Paths.get("C:\\\\Users\\\\OMKAR\\\\Downloads\\Omkar.pdf"), a);
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}
}
