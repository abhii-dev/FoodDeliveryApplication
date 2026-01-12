<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.Collection" %>
<%@ page import="com.jdbc.model.Cart" %>
<%@ page import="com.jdbc.model.CartItem" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Poppins',sans-serif;
}

body{
    background:#f4f6f8;
    color:#333;
}

header{
    background:#ff5a5f;
    padding:20px;
    color:#fff;
}

header h1{
    text-align:center;
}

.container{
    max-width:1100px;
    margin:40px auto;
    padding:0 20px;
}

.cart-layout{
    display:grid;
    grid-template-columns:2fr 1fr;
    gap:30px;
}

.cart-item{
    background:#fff;
    border-radius:16px;
    padding:20px;
    display:flex;
    gap:20px;
    box-shadow:0 8px 20px rgba(0,0,0,0.08);
    margin-bottom:20px;
}

.cart-item img{
    width:120px;
    height:120px;
    object-fit:cover;
    border-radius:12px;
}

.item-details{
    flex:1;
}

.item-details h3{
    font-size:18px;
    margin-bottom:6px;
}

.item-details p{
    font-size:14px;
    color:#666;
}

.price{
    margin-top:8px;
    font-weight:600;
    color:#ff5a5f;
}

.actions{
    display:flex;
    flex-direction:column;
    justify-content:space-between;
}

.qty-box{
    display:flex;
    align-items:center;
    gap:10px;
}

.qty-box button{
    width:30px;
    height:30px;
    border:none;
    background:#ff5a5f;
    color:#fff;
    border-radius:6px;
    cursor:pointer;
}

.remove-btn{
    background:#e74c3c;
    border:none;
    padding:6px 10px;
    color:#fff;
    border-radius:6px;
    cursor:pointer;
}

.summary{
    background:#fff;
    border-radius:16px;
    padding:20px;
    box-shadow:0 8px 20px rgba(0,0,0,0.08);
    height:fit-content;
}

.summary h3{
    margin-bottom:15px;
}

.summary-row{
    display:flex;
    justify-content:space-between;
    margin-bottom:10px;
}

.total{
    font-size:18px;
    font-weight:700;
}

.checkout{
    display:block;
    text-align:center;
    background:#ff5a5f;
    color:#fff;
    padding:12px;
    border-radius:10px;
    text-decoration:none;
    margin-top:15px;
}

.empty{
    text-align:center;
    padding:60px;
    background:#fff;
    border-radius:16px;
}

/* BACK TO MENU BUTTON */
.back-btn {
    display: inline-block;
    text-decoration: none;
    padding: 10px 18px;
    background: linear-gradient(90deg, #ff5a5f, #ff8a00);
    color: #fff;
    border-radius: 10px;
    font-weight: 500;
    transition: opacity 0.3s ease;
    margin-bottom: 30px;
}

.back-btn:hover {
    opacity:0.9;
}
</style>
</head>

<body>

<header>
    <h1>Your Shopping Cart</h1>
</header>

<div class="container">

<%
Cart cart = (Cart) session.getAttribute("cart");
Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");

if(cart == null || cart.getItems().isEmpty()){
%>

<div class="empty">
    <h2>Your cart is empty</h2>
    <p>Add items from the menu to continue</p>
    <br>
    <a href="menu?restaurantId=<%=restaurantId%>" class="checkout">Browse Menu</a>
</div>

<%
} else {
Collection<CartItem> items = cart.getItems();
%>

<!-- BACK TO MENU BUTTON -->
<a href="menu?restaurantId=<%=restaurantId%>" class="back-btn">← Back to Menu</a>

<div class="cart-layout">

<!-- CART ITEMS -->
<div>

<%
for(CartItem item : items){
%>

<div class="cart-item">

    <img src="<%=item.getImagePath()%>" alt="<%=item.getName()%>">

    <div class="item-details">
        <h3><%=item.getName()%></h3>
        <p><%=item.getDescription()%></p>
        <div class="price">₹<%=item.getPrice()%></div>
    </div>

    <div class="actions">

        <!-- UPDATE FORM -->
        <form action="cart">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="itemId" value="<%=item.getCartId()%>">
            <input type="hidden" name="restaurantId" value="<%=restaurantId%>">

            <div class="qty-box">
                <button name="incdec" value="sub">−</button>
                <span><%=item.getQuantity()%></span>
                <button name="incdec" value="addition">+</button>
            </div>
        </form>

        <!-- REMOVE -->
        <form action="cart">
            <input type="hidden" name="action" value="remove">
            <input type="hidden" name="itemId" value="<%=item.getCartId()%>">
            <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
            <button class="remove-btn">Remove</button>
        </form>

    </div>

</div>

<%
}
%>

</div>

<!-- SUMMARY -->
<div class="summary">
    <h3>Order Summary</h3>

    <div class="summary-row">
        <span>Items</span>
        <span><%=items.size()%></span>
    </div>

    <div class="summary-row total">
        <span>Total</span>
        <span>₹<%=cart.getTotalPrice()%></span>
    </div>

    <a href="checkout.jsp" class="checkout">Proceed to Checkout</a>
</div>

</div>

<%
}
%>

</div>

</body>
</html>
