//package com.jdbc.servlets;
//
//import java.io.IOException;
//
//import com.jdbc.daoImp.MenuImp;
//import com.jdbc.model.Cart;
//import com.jdbc.model.CartItem;
//import com.jdbc.model.MenuModel;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//
//@WebServlet("/cart")
//public class CartServlet extends HttpServlet{
//	
//	@Override
//	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		
//		HttpSession session = req.getSession();
//		Cart cart = (Cart)session.getAttribute("cart");
//		Integer oldRestaurantId = (Integer)session.getAttribute("oldRestaurantId");
//		
//		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
//		
//		if(cart == null || oldRestaurantId != restaurantId) {
//			cart = new Cart();
//			session.setAttribute("cart", cart);
//			session.setAttribute("oldRestaurantId", restaurantId);
//		}
//		
//		
//		String action = req.getParameter("action");
//		if(action.equals("add")) {
//			addItemCart(req, cart);
//			
//		}else if(action.equals("update")) {
//			updateItemCart(req, cart);
//		}else if(action.equals("delete")) {
//			deleteItemCart(req, cart);
//		}
//		
//		  resp.sendRedirect("cart.jsp");
//		
//		
//	}
//	
//	
//	private void addItemCart(HttpServletRequest req, Cart cart) {
//		int itemId = Integer.parseInt(req.getParameter("itemId"));
//		int quantity = Integer.parseInt(req.getParameter("quantity"));
//		
//		MenuImp menuImp = new MenuImp();
//		MenuModel menu = menuImp.getMenu(itemId);
//		String itemName = menu.getItemName();
//	    double price = menu.getPrice();
//	    
//	    CartItem cartItem = new CartItem(itemId, itemName, quantity, price);
//	    
//	    cart.addItem(cartItem);
//	}
//
//	private void updateItemCart(HttpServletRequest req, Cart cart) {
//
//        try {
//            int itemId = Integer.parseInt(req.getParameter("itemId"));
//            String method = req.getParameter("method"); // addition / sub
//
//            CartItem cartItem = cart.getAllItems().get(itemId);
//
//            if (cartItem != null) {
//                cart.updateCartItem(cartItem, method);
//
//                // Remove item if quantity becomes zero
//                if (cartItem.getQuantity() <= 0) {
//                    cart.deleteItem(itemId);
//                }
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    // ---------------- DELETE ITEM ----------------
//    private void deleteItemCart(HttpServletRequest req, Cart cart) {
//
//        try {
//            int itemId = Integer.parseInt(req.getParameter("itemId"));
//            cart.deleteItem(itemId);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
//
package com.jdbc.servlets;

import java.io.IOException;
import java.util.Map;

import com.jdbc.daoImp.MenuImp;
import com.jdbc.model.Cart;
import com.jdbc.model.CartItem;
import com.jdbc.model.MenuModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		HttpSession session = req.getSession();

		Cart cart = (Cart) session.getAttribute("cart");
		Integer oldRestaurantId = (Integer) session.getAttribute("oldRestaurantId");

		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));

		if (cart == null || oldRestaurantId != restaurantId) {
			cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("oldRestaurantId", restaurantId);
		}

		String action = req.getParameter("action");

		if (action.equals("add")) {
			addItemCart(req, cart);

		} else if (action.equals("update")) {
			updateItemCart(req, cart);

		} else if (action.equals("remove")) {
			deleteItemCart(req, cart);
		}

		resp.sendRedirect("cart.jsp");
	}

	// ---------------- ADD ITEM ----------------
	private void addItemCart(HttpServletRequest req, Cart cart) {

		try {
			int itemId = Integer.parseInt(req.getParameter("itemId"));
			int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
			int quantity = Integer.parseInt(req.getParameter("quantity"));

			MenuImp menuImp = new MenuImp();
			MenuModel menu = menuImp.getMenu(itemId);

			String itemName = menu.getItemName();
			double price = menu.getPrice();
			String description = menu.getDescription();
			String imagePath = menu.getImagePath();

			CartItem cartItem = new CartItem(
					itemId,
					restaurantId,
					quantity,
					itemName,
					price,
					description,
					imagePath
			);

			cart.addItem(cartItem);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	// ---------------- UPDATE ITEM ----------------
	private void updateItemCart(HttpServletRequest req, Cart cart) {

		try {
			int itemId = Integer.parseInt(req.getParameter("itemId"));
			String method = req.getParameter("incdec"); // addition / sub

			Map<Integer, CartItem> items = cart.getAllItems();
			CartItem cartItem = items.get(itemId);

			if (cartItem != null) {
				cart.updateCartItem(cartItem, method);

				if (cartItem.getQuantity() == 0) {
					cart.deleteItem(itemId);
				}
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	// ---------------- DELETE ITEM ----------------
	private void deleteItemCart(HttpServletRequest req, Cart cart) {

		try {
			int itemId = Integer.parseInt(req.getParameter("itemId"));
			cart.deleteItem(itemId);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
