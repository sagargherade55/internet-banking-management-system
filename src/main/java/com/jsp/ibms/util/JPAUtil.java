package com.jsp.ibms.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import jakarta.persistence.Entity;

public class JPAUtil {

	private static EntityManagerFactory emf= Persistence.createEntityManagerFactory("sagar");

	public JPAUtil() {
		
	}
	
	public static EntityManager getEMF() {
		return emf.createEntityManager();
	}
}
