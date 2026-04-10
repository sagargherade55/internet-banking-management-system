package com.jsp.ibms.driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.jsp.ibms.entity.Users;

public class IBMSDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("sagar");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		

	}

}
