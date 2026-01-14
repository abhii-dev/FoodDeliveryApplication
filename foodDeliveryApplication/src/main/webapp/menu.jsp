<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.jdbc.model.MenuModel" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurant Menu</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">

<style>
:root{
  --bg:#f4f5f7;
  --card:#ffffff;
  --primary:#dc2626;
  --text:#111827;
  --muted:#6b7280;
  --rating:#16a34a;
}

*{
  margin:0;
  padding:0;
  box-sizing:border-box;
  font-family:'Inter',sans-serif;
}

body{
  background:var(--bg);
}

/* TOP ACCENT BAR */
.top-accent{
  position:fixed;
  top:0;
  left:0;
  width:100%;
  height:6px;
  background:var(--primary);
  z-index:2000;
}

/* HEADER */
.header{
  padding:70px 70px 25px; /* moved up */
}

.header h1{
  font-size:26px;
  font-weight:700;
  color:var(--primary);
}

.header p{
  font-size:14px;
  color:var(--muted);
  margin-bottom:18px;
}

.back-btn{
  display:inline-block;
  background:var(--primary);
  color:#fff;
  padding:8px 16px;
  border-radius:12px;
  font-size:13px;
  text-decoration:none;
}

/* GRID */
.menu-container{
  padding:20px 70px 80px;
  display:grid;
  grid-template-columns:repeat(auto-fill,minmax(260px,1fr));
  gap:28px;
}

/* PRODUCT TILE CARD */
.menu-card{
  background:var(--card);
  border-radius:18px;
  overflow:hidden;
  box-shadow:0 8px 25px rgba(0,0,0,.08);
  transition:.3s ease;
}

.menu-card:hover{
  transform:translateY(-6px);
  box-shadow:0 16px 40px rgba(0,0,0,.15);
}

/* IMAGE */
.menu-card img{
  width:100%;
  height:180px;
  object-fit:cover;
}

/* CONTENT */
.menu-content{
  padding:14px 16px 16px;
}

.menu-content h3{
  font-size:16px;
  font-weight:600;
  margin-bottom:4px;
}

.menu-desc{
  font-size:12px;
  color:var(--muted);
  margin-bottom:12px;
  line-height:1.4;
}

/* BOTTOM ROW */
.menu-footer{
  display:flex;
  justify-content:space-between;
  align-items:center;
}

.rating{
  background:var(--rating);
  color:#fff;
  padding:4px 8px;
  border-radius:999px;
  font-size:11px;
  font-weight:600;
}

.price{
  font-size:15px;
  font-weight:700;
  color:var(--primary);
}

/* BUTTON */
.add-btn{
  width:100%;
  margin-top:10px;
  border:none;
  background:var(--primary);
  color:#fff;
  padding:10px;
  border-radius:10px;
  font-size:13px;
  font-weight:600;
  cursor:pointer;
}

/* MOBILE */
@media(max-width:768px){
  .menu-container,.header{
    padding-left:25px;
    padding-right:25px;
  }
}
</style>
</head>

<body>

<div class="top-accent"></div>

<header class="header">
  <h1>Our Menu</h1>
  <p>Select your favorite dishes</p>
  <a href="restaurant" class="back-btn">← Back</a>
</header>

<section class="menu-container">

<%
List<MenuModel> allMenuRestaurantId =
    (List<MenuModel>)request.getAttribute("allMenuRestaurantId");

for(MenuModel menu : allMenuRestaurantId) {
%>

<div class="menu-card">
  <img src="<%=menu.getImagePath() != null && !menu.getImagePath().isEmpty() ? menu.getImagePath() : "https://source.unsplash.com/400x300/?food" %>">

  <div class="menu-content">
    <h3><%=menu.getItemName() %></h3>
    <p class="menu-desc"><%=menu.getDescription() %></p>

    <div class="menu-footer">
      <span class="rating">⭐ <%=menu.getRating() %></span>
      <span class="price">₹<%=menu.getPrice() %></span>
    </div>

    <form action="cart">
      <input type="hidden" name="itemId" value="<%=menu.getMenuId() %>">
      <input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId() %>">
      <input type="hidden" name="quantity" value="1">
      <input type="hidden" name="action" value="add">
      <input type="submit" value="Add to cart" class="add-btn">
    </form>
  </div>
</div>

<%
}
%>

</section>

</body>
</html>
