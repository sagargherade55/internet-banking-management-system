package com.jsp.ibms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.jsp.ibms.dao.UserDao;
import com.jsp.ibms.entity.Users;

@WebServlet("/login")
public class LoginController extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		System.out.println("Email: "+email);
		System.out.println("Pass: "+password);
		
		
		Users users = UserDao.login(email, password);
		HttpSession session = req.getSession();
		session.setAttribute("name", users.getName());
		
		if (users!=null) {
			resp.sendRedirect("dashboard.jsp");
		}else {
			System.out.println("null");
		}
		
	}
}
