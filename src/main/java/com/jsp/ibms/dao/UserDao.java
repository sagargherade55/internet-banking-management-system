package com.jsp.ibms.dao;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import com.jsp.ibms.entity.Users;
import com.jsp.ibms.util.JPAUtil;

public class UserDao {

	public static Users login(String email, String password) {
		EntityManager em = JPAUtil.getEMF();
		System.out.println("Email");
		System.out.println("Pass");
		
		try {
			Query query = em.createQuery("from Users u where u.email=?1 and u.password=?2");
			query.setParameter(1, email);
			query.setParameter(2, password);
			
			return (Users)query.getSingleResult();
		} catch (Exception e) {
			return null;
		}
	}
}
