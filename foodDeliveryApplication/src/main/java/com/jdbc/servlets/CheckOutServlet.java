package com.jdbc.servlets;

import java.io.IOException;
import java.sql.Timestamp;

import com.jdbc.daoImp.OrderDaoImp;
import com.jdbc.daoImp.OrderItemImp;
import com.jdbc.model.Cart;
import com.jdbc.model.CartItem;
import com.jdbc.model.OrderItemModel;
import com.jdbc.model.OrderModel;
import com.jdbc.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/checkout")
public class CheckOutServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		UserModel user = (UserModel)session.getAttribute("user");
		int restaurantId = (Integer)session.getAttribute("oldRestaurantId");
		String address = req.getParameter("address");
		String paymentMethod = req.getParameter("paymentMethod");
		
		
		if(user==null) {
			RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
			return;
		}
		
		if(cart != null && user!=null  && !cart.getItems().isEmpty()) {
			OrderModel order = new OrderModel();
			order.setUserId(user.getId());
			order.setRestId(restaurantId);
			order.setOrderDate(new Timestamp(System.currentTimeMillis()));
			order.setCity(address);
			order.setStatus("Pending");
			order.setPaymentMode(paymentMethod);
			
			double totalAmount = 0.0;
			
			for (CartItem item : cart.getItems()) {
				totalAmount = totalAmount + item.getQuantity() * item.getPrice();
				
				
			}
			
			order.setTotalAmount(totalAmount);
			
			OrderDaoImp orderDaoImp = new OrderDaoImp();
			int orderId = orderDaoImp.add(order);
			
			for (CartItem item : cart.getItems()) {
				int itemId = item.getCartId();
				int quantity = item.getQuantity();
				double totalPrice = item.getPrice();
				
				OrderItemModel orderItem = new OrderItemModel();
				
				orderItem.setOrderId(orderId);
				orderItem.setMenuId(itemId);
				orderItem.setQuantity(quantity);
				orderItem.setTotalAmount(totalPrice);
				
				OrderItemImp orderItemImp = new OrderItemImp();
				orderItemImp.add(orderItem);
				
				
			}
			
			
			
			session.removeAttribute("cart");
			session.removeAttribute("oldRestaurantId");
			
			resp.sendRedirect("orderConfirm.jsp");
			
			
			
		}else {
			resp.sendRedirect("cart.jsp");
		}
		
		
	}

}
