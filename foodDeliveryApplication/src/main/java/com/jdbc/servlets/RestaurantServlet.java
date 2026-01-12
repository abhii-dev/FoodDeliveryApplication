package com.jdbc.servlets;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import com.jdbc.daoImp.RestaurantDaoImp;
import com.jdbc.model.RestaurantModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurant")
public class RestaurantServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		
		
		RestaurantDaoImp restaurantDaoImp = new RestaurantDaoImp();
		
		List<RestaurantModel> allRest = restaurantDaoImp.getAllRest();
		for (RestaurantModel restaurantModel : allRest) {
			
		}
		req.setAttribute("allRest", allRest);
		RequestDispatcher rd = req.getRequestDispatcher("Restaurant.jsp");
		rd.forward(req, resp);
		
	}
		
	

}
