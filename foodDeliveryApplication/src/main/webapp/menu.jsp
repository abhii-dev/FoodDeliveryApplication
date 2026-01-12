<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.jdbc.model.MenuModel" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Restaurant Menu</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">

<style>
*{
  margin:0;
  padding:0;
  box-sizing:border-box;
  font-family:'Poppins',sans-serif;
}

body{
  background:linear-gradient(180deg,#fafafa,#f0f0f0);
  color:#333;
}

/* HEADER */
.header{
  padding:40px 20px;
  text-align:center;
}

.header h1{
  font-size:32px;
  margin-bottom:8px;
}

.header p{
  color:#777;
  font-size:15px;
  margin-bottom:20px;
}

/* BACK BUTTON */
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
  opacity: 0.9;
}

/* MENU GRID */
.menu-container{
  padding:30px 60px;
  display:grid;
  grid-template-columns:repeat(auto-fill,minmax(260px,1fr));
  gap:30px;
}

/* MENU CARD */
.menu-card{
  background:#fff;
  border-radius:18px;
  overflow:hidden;
  box-shadow:0 10px 25px rgba(0,0,0,0.08);
  transition:all .35s ease;
}

.menu-card:hover{
  transform:translateY(-8px);
  box-shadow:0 18px 40px rgba(0,0,0,0.15);
}

.menu-card img{
  width:100%;
  height:180px;
  object-fit:cover;
  transition:transform .4s ease;
}

.menu-card:hover img{
  transform:scale(1.08);
}

.menu-content{
  padding:16px;
}

.menu-content h3{
  font-size:18px;
  margin-bottom:6px;
}

.menu-desc{
  font-size:14px;
  color:#666;
  margin-bottom:10px;
}

.menu-info{
  display:flex;
  justify-content:space-between;
  align-items:center;
  margin-bottom:12px;
}

.rating{
  background:#1c9c5e;
  color:#fff;
  padding:4px 8px;
  border-radius:6px;
  font-size:13px;
}

.price{
  font-weight:600;
  color:#ff5a5f;
  font-size:16px;
}

/* BUTTON */
.add-btn{
  width:100%;
  padding:10px;
  border:none;
  border-radius:10px;
  background:linear-gradient(90deg,#ff5a5f,#ff8a00);
  color:#fff;
  font-size:14px;
  font-weight:500;
  cursor:pointer;
  transition:opacity .3s ease;
}

.add-btn:hover{
  opacity:0.9;
}

/* RESPONSIVE */
@media(max-width:768px){
  .menu-container{
    padding:20px;
  }
}
</style>
</head>

<body>

<header class="header">
  <h1>Our Menu</h1>
  <p>Choose your favorite dishes</p>

  <!-- Back Button -->
  <a href="restaurant" class="back-btn">← Back to Restaurants</a>
</header>

<section class="menu-container">

<%
List<MenuModel> allMenuRestaurantId = (List<MenuModel>)request.getAttribute("allMenuRestaurantId");

for(MenuModel menu : allMenuRestaurantId) {
%>
  <div class="menu-card">
    <img src="<%=menu.getImagePath() != null && !menu.getImagePath().isEmpty() ? menu.getImagePath() : "https://source.unsplash.com/400x300/?food" %>">
    <div class="menu-content">
      <h3><%=menu.getItemName() %></h3>
      <p class="menu-desc"><%=menu.getDescription() %></p>
      <div class="menu-info">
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
