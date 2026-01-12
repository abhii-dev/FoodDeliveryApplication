//package com.jdbc.model;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import com.mysql.cj.x.protobuf.MysqlxCrud.Collection;
//
//public class Cart {
//	
//	private Map<Integer, CartItem> items;
//	
//	public Cart() {
//		this.items = new HashMap<>();
//	}
//	
//	public void addItem(CartItem item) {
//		int itemId = item.getCartId();
//		if(items.containsKey(itemId)) {
//			CartItem existingItem = items.get(itemId);
//			int newQua = item.getQuantity();
//			int oldQua = existingItem.getQuantity();
//			int sumQua = newQua + oldQua;
//			existingItem.setQuantity(sumQua);
//			
//			
//		}else {
//			items.put(itemId, item);
//		}
//	}
//	
//	public void updateCartItem(CartItem cartItem,String method) { 
//		 
//		int itemId = cartItem.getCartId();
//
//		if (items.containsKey(itemId)) {
//			CartItem item = items.get(itemId);
//			if(method.equals("addition")) {
//				int quantity = item.getQuantity();
//				item.setQuantity(quantity + 1);	
//			}else if(method.equals("sub")) {
//				int quantity = item.getQuantity();
//				if(quantity>0) {
//					item.setQuantity(quantity - 1);		
//				}
//			}
//
//
//		}
//
//	}
//
//	public void deleteItem(int itemId) {
//
//		if (items.containsKey(itemId)) {
//
//			items.remove(itemId);
//
//		}
//
//	}
//	
//
//	public Collection<CartItem> getItems() {
//		return items.values();
//	}  
//	
//	public Map<Integer, CartItem> getAllItems() {
//		
//		return items;
//		
//	} 
//	
//	
//
//	public void setItems(Map<Integer, CartItem> items) {
//		this.items = items;
//	}
//	
//	public double getTotalPrice() {
//		double totalPrice=0;
//		
//		for (CartItem item : items.values()) {
//			
//			totalPrice = totalPrice + ( item.getPrice() * item.getQuantity() );
//			
//		}
//		
//		return totalPrice ;
//	}
//	 
//	
//
//}
//
//}
package com.jdbc.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

public class Cart {

    private Map<Integer, CartItem> items;

    public Cart() {
        this.items = new HashMap<>();
    }

    // Add item to cart
    public void addItem(CartItem item) {
        int itemId = item.getCartId();

        if (items.containsKey(itemId)) {
            CartItem existingItem = items.get(itemId);
            int sumQuantity = existingItem.getQuantity() + item.getQuantity();
            existingItem.setQuantity(sumQuantity);
        } else {
            items.put(itemId, item);
        }
    }

    // Update cart item quantity
    public void updateCartItem(CartItem cartItem, String method) {
        int itemId = cartItem.getCartId();

        if (items.containsKey(itemId)) {
            CartItem item = items.get(itemId);

            if ("addition".equals(method)) {
                item.setQuantity(item.getQuantity() + 1);

            } else if ("sub".equals(method)) {
                if (item.getQuantity() > 1) {
                    item.setQuantity(item.getQuantity() - 1);
                }
            }
        }
    }

    // Delete item from cart
    public void deleteItem(int itemId) {
        items.remove(itemId);
    }

    // Get all cart items as Collection
    public Collection<CartItem> getItems() {
        return items.values();
    }
    

    // Get full cart map
    public Map<Integer, CartItem> getAllItems() {
        return items;
    }

    public void setItems(Map<Integer, CartItem> items) {
        this.items = items;
    }

    // Calculate total cart price
    public double getTotalPrice() {
        double totalPrice = 0.0;

        for (CartItem item : items.values()) {
            totalPrice += item.getPrice() * item.getQuantity();
        }

        return totalPrice;
    }
}
