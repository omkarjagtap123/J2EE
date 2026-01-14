package com.main;

import javax.persistence.EntityManager;

import com.util.Connection;

public class Main {
public static void main(String[] args) {
	
	EntityManager entityManager = Connection.getEntityManager();
	
}
}
