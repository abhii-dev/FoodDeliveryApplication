package com.jdbc.servlets;

import java.io.IOException;

import com.jdbc.daoImp.UserDaoImp;
import com.jdbc.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class LoginServelt extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("Login hit");
		try {
			String email = req.getParameter("email");
            String password = req.getParameter("password");
			
			UserDaoImp userDaoImp = new UserDaoImp();
			UserModel user = userDaoImp.getUserByEmail(email);
			
			if(user==null || !password.equals(user.getPassword())) {
				req.setAttribute("validation", "invalid");
				RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
				rd.forward(req, resp);
				return;
				
				
			}else {
				HttpSession session = req.getSession();
				session.setAttribute("user", user);
				resp.sendRedirect("restaurant");
			}
		}catch(Exception e) {
			
		}
	}

}
