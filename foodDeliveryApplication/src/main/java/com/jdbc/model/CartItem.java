//package com.jdbc.model;
//
//public class CartItem {
//	private int cartId;
//	private String name;
//	private int quantity;
//	private double price;
//	
//	public CartItem() {
//		
//		
//	}
//	public CartItem(int cartId, String name, int quantity, double price) {
//		super();
//		this.cartId = cartId;
//		this.name = name;
//		this.quantity = quantity;
//		this.price = price;
//	}
//	
//	
//	public int getCartId() {
//		return cartId;
//	}
//	public void setCartId(int cartId) {
//		this.cartId = cartId;
//		
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public int getQuantity() {
//		return quantity;
//	}
//	public void setQuantity(int quantity) {
//		this.quantity = quantity;
//	}
//	public double getPrice() {
//		return price;
//	}
//	public void setPrice(double price) {
//		this.price = price;
//	}
//	
//	
//	@Override
//	public String toString() {
//		return "CartItem [cartId=" + cartId + ", name=" + name + ", quantity=" + quantity + ", price=" + price + "]";
//	}
//	
//	
//	
//	
//	
//	
//	
//
//}
package com.jdbc.model;

public class CartItem {

	private int cartId;          // itemId
	private int restaurantId;    // ✅ added
	private String name;
	private int quantity;
	private double price;
	private String description;  // ✅ added
	private String imagePath;    // ✅ added

	// Default constructor
	public CartItem() {
	}

	// ✅ OLD constructor (kept for backward compatibility)
	public CartItem(int cartId, String name, int quantity, double price) {
		this.cartId = cartId;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}

	// ✅ NEW constructor (to match hotel version & servlet logic)
	public CartItem(int cartId, int restaurantId, int quantity,
					String name, double price,
					String description, String imagePath) {

		this.cartId = cartId;
		this.restaurantId = restaurantId;
		this.quantity = quantity;
		this.name = name;
		this.price = price;
		this.description = description;
		this.imagePath = imagePath;
	}

	// -------- Getters & Setters --------

	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	@Override
	public String toString() {
		return "CartItem [cartId=" + cartId +
				", restaurantId=" + restaurantId +
				", name=" + name +
				", quantity=" + quantity +
				", price=" + price +
				", description=" + description +
				", imagePath=" + imagePath + "]";
	}
}
