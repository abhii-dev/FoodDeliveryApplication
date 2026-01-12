package com.jdbc.servlets;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import com.jdbc.daoImp.MenuImp;
import com.jdbc.model.MenuModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/menu")
public class MenuServelet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		MenuImp menuImp = new MenuImp();
		List<MenuModel> allMenuRestaurantId = menuImp.getAllMenuRestaurantId(restaurantId);
		
		for(MenuModel menu : allMenuRestaurantId) {
			System.out.println(menu);
		}
		
		
		req.setAttribute("allMenuRestaurantId", allMenuRestaurantId);
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
	}

}
