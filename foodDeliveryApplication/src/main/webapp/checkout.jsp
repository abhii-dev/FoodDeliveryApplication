<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.jdbc.model.*" %>

<%
UserModel user = (UserModel) session.getAttribute("user");
Cart cart = (Cart) session.getAttribute("cart");

if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}
if (cart == null || cart.getItems().isEmpty()) {
    response.sendRedirect("cart.jsp");
    return;
}

double total = 0;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">

<style>
:root{
  --bg:#f4f5f7;
  --card:#ffffff;
  --primary:#dc2626;
  --muted:#6b7280;
}

*{margin:0;padding:0;box-sizing:border-box;font-family:'Inter',sans-serif;}
body{background:var(--bg);}

/* Top bar */
.top-accent{height:6px;background:var(--primary);}

/* Page */
.page{
  max-width:1100px;
  margin:auto;
  padding:40px 70px 80px;
}

/* Title */
.title{
  display:flex;
  justify-content:space-between;
  align-items:center;
  margin-bottom:10px;
}
.title h1{color:var(--primary);}

/* User */
.user-info{
  font-size:14px;
  color:var(--muted);
  margin-bottom:25px;
}

/* Layout */
.checkout-layout{
  display:grid;
  grid-template-columns:2fr 1fr;
  gap:40px;
}

/* Card */
.card{
  background:var(--card);
  border-radius:22px;
  padding:26px;
  box-shadow:0 12px 35px rgba(0,0,0,.08);
}

/* Order list */
.order-row{
  display:flex;
  justify-content:space-between;
  margin-bottom:14px;
  font-size:14px;
}
.order-row strong{font-weight:600;}

.total-bar{
  margin-top:25px;
  padding:16px;
  background:#fee2e2;
  border-radius:16px;
  font-size:18px;
  font-weight:700;
  display:flex;
  justify-content:space-between;
  color:#b91c1c;
}

/* Form */
label{
  font-size:13px;
  color:var(--muted);
}
textarea,select{
  width:100%;
  padding:14px;
  margin-top:6px;
  margin-bottom:20px;
  border-radius:14px;
  border:1px solid #e5e7eb;
  font-size:14px;
}

/* Button */
.place-btn{
  width:100%;
  background:var(--primary);
  color:white;
  border:none;
  padding:16px;
  border-radius:16px;
  font-size:16px;
  font-weight:600;
}

/* Mobile */
@media(max-width:900px){
  .checkout-layout{grid-template-columns:1fr;}
  .page{padding:30px 25px;}
}
</style>
</head>

<body>

<div class="top-accent"></div>

<div class="page">

<div class="title">
  <h1>Checkout</h1>
  <span>Secure Payment</span>
</div>

<div class="user-info">
  Logged in as <strong><%= user.getName() %></strong>
</div>

<div class="checkout-layout">

<!-- LEFT -->
<div class="card">
  <h3>Your Order</h3><br>

<%
for(CartItem item : cart.getItems()){
  double price = item.getQuantity() * item.getPrice();
  total += price;
%>
  <div class="order-row">
    <span><%=item.getName()%> × <%=item.getQuantity()%></span>
    <strong>₹<%=price%></strong>
  </div>
<%}%>

  <div class="total-bar">
    <span>Total</span>
    <span>₹<%=total%></span>
  </div>
</div>

<!-- RIGHT -->
<div class="card">
  <h3>Delivery & Payment</h3><br>

  <form action="checkout" method="post">
    <label>Delivery Address</label>
    <textarea name="address" required></textarea>

    <label>Payment Method</label>
    <select name="paymentMethod">
      <option>Cash on Delivery</option>
      <option>Credit Card</option>
      <option>Debit Card</option>
    </select>

    <button class="place-btn">Confirm & Pay</button>
  </form>
</div>

</div>

</div>

</body>
</html>
