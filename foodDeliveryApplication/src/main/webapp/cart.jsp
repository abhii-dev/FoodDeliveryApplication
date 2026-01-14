<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.Collection" %>
<%@ page import="com.jdbc.model.Cart" %>
<%@ page import="com.jdbc.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">

<style>
:root{
  --bg:#f4f5f7;
  --card:#ffffff;
  --primary:#dc2626;
  --text:#111827;
  --muted:#6b7280;
}

*{
  margin:0;
  padding:0;
  box-sizing:border-box;
  font-family:'Inter',sans-serif;
}

body{ background:var(--bg); }

/* Top bar */
.top-accent{
  height:6px;
  background:var(--primary);
}

/* Page */
.page{
  max-width:1200px;
  margin:auto;
  padding:40px 70px;
}

/* Header row */
.header-row{
  display:flex;
  align-items:center;
  gap:14px;
  margin-bottom:30px;
}

.page h1{
  font-size:26px;
  font-weight:700;
  color:var(--primary);
}

/* Back icon */
.back-btn{
  width:38px;
  height:38px;
  border-radius:12px;
  background:var(--primary);
  color:white;
  display:flex;
  align-items:center;
  justify-content:center;
  font-size:18px;
  text-decoration:none;
}

/* Layout */
.cart-grid{
  display:grid;
  grid-template-columns:2.2fr 1fr;
  gap:40px;
}

/* Cards */
.cart-card{
  background:var(--card);
  border-radius:18px;
  display:flex;
  gap:18px;
  padding:18px;
  box-shadow:0 10px 30px rgba(0,0,0,.08);
  transition:.3s;
}
.cart-card:hover{
  transform:translateY(-4px);
  box-shadow:0 18px 50px rgba(0,0,0,.12);
}
.cart-card img{
  width:110px;
  height:110px;
  border-radius:14px;
  object-fit:cover;
}

/* Info */
.card-info h3{ font-size:16px; margin-bottom:6px; }
.card-info p{ font-size:13px; color:var(--muted); margin-bottom:10px; }
.card-price{ color:var(--primary); font-weight:700; }

/* Controls */
.card-controls{
  display:flex;
  flex-direction:column;
  justify-content:space-between;
  align-items:flex-end;
}
.qty{
  display:flex;
  gap:10px;
  align-items:center;
}
.qty button{
  width:32px;
  height:32px;
  background:var(--primary);
  color:white;
  border:none;
  border-radius:8px;
  font-size:18px;
}
.remove{
  background:#ef4444;
  border:none;
  color:white;
  padding:6px 12px;
  border-radius:10px;
  font-size:12px;
}

/* Summary */
.summary{
  background:var(--card);
  border-radius:22px;
  padding:26px;
  box-shadow:0 10px 30px rgba(0,0,0,.08);
  position:sticky;
  top:30px;
}
.sum-row{ display:flex; justify-content:space-between; margin-bottom:14px; }
.sum-total{ font-size:20px; font-weight:700; }
.checkout{
  width:100%;
  background:var(--primary);
  color:white;
  border:none;
  padding:14px;
  border-radius:14px;
  margin-top:20px;
  font-size:15px;
  font-weight:600;
}

/* Empty */
.empty{
  background:var(--card);
  padding:80px;
  text-align:center;
  border-radius:24px;
  box-shadow:0 10px 30px rgba(0,0,0,.08);
}

/* Mobile */
@media(max-width:900px){
  .cart-grid{ grid-template-columns:1fr; }
  .page{ padding:30px 25px; }
}
</style>
</head>

<body>

<div class="top-accent"></div>

<div class="page">

<div class="header-row">
  <a href="menu?restaurantId=<%= (Integer)session.getAttribute("oldRestaurantId") %>" class="back-btn">←</a>
  <h1>Your Cart</h1>
</div>

<%
Cart cart = (Cart) session.getAttribute("cart");
Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");

if(cart == null || cart.getItems().isEmpty()){
%>

<div class="empty">
  <h2>Your cart is empty</h2>
  <p>Add items to continue</p>
  <a href="restaurant" class="checkout" style="text-decoration:none;display:inline-block;">Browse Restaurants</a>
</div>

<%
} else {
Collection<CartItem> items = cart.getItems();
%>

<div class="cart-grid">

<div>
<% for(CartItem item : items){ %>
  <div class="cart-card">
    <img src="<%=item.getImagePath()%>">
    <div class="card-info">
      <h3><%=item.getName()%></h3>
      <p><%=item.getDescription()%></p>
      <div class="card-price">₹<%=item.getPrice()%></div>
    </div>
    <div class="card-controls">
      <form action="cart">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="itemId" value="<%=item.getCartId()%>">
        <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
        <div class="qty">
          <button name="incdec" value="sub">−</button>
          <span><%=item.getQuantity()%></span>
          <button name="incdec" value="addition">+</button>
        </div>
      </form>
      <form action="cart">
        <input type="hidden" name="action" value="remove">
        <input type="hidden" name="itemId" value="<%=item.getCartId()%>">
        <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
        <button class="remove">Remove</button>
      </form>
    </div>
  </div>
<% } %>
</div>

<div class="summary">
  <h3>Order Summary</h3>
  <div class="sum-row"><span>Items</span><span><%=items.size()%></span></div>
  <div class="sum-row sum-total"><span>Total</span><span>₹<%=cart.getTotalPrice()%></span></div>
  <a href="checkout.jsp"><button class="checkout">Proceed to Checkout</button></a>
</div>

</div>

<% } %>

</div>

</body>
</html>
