<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, com.jdbc.model.RestaurantModel" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Foodie</title>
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
  color:var(--text);
}

/* NAVBAR */
.navbar{
  position:fixed;
  top:18px;
  left:50%;
  transform:translateX(-50%);
  width:90%;
  max-width:1200px;
  background:#fff;
  padding:16px 30px;
  border-radius:18px;
  display:flex;
  justify-content:space-between;
  align-items:center;
  box-shadow:0 8px 25px rgba(0,0,0,.08);
  z-index:1000;
}

.logo{
  font-size:22px;
  font-weight:700;
  color:var(--primary);
}

.nav-links{
  list-style:none;
  display:flex;
  gap:28px;
}

.nav-links a{
  text-decoration:none;
  color:var(--text);
  font-weight:500;
  font-size:14px;
  padding:8px 14px;
  border-radius:10px;
  transition:.2s;
}

.nav-links a:hover{
  background:var(--primary);
  color:#fff;
}

/* TITLE */
.page-title{
  padding:120px 70px 20px;
}

.page-title h2{
  font-size:24px;
  font-weight:700;
  color:var(--primary);
}

.page-title p{
  font-size:14px;
  color:var(--muted);
}

/* GRID */
.restaurant-container{
  padding:20px 70px 90px;
  display:grid;
  grid-template-columns:repeat(auto-fill,minmax(260px,1fr));
  gap:30px;
}

/* STAGGERED */
.restaurant-card:nth-child(3n){
  transform:translateY(25px);
}
.restaurant-card:nth-child(4n){
  transform:translateY(-20px);
}

/* CARD */
.restaurant-card{
  position:relative;
  background:var(--card);
  border-radius:22px;
  overflow:hidden;
  box-shadow:0 10px 30px rgba(0,0,0,.08);
  transition:.4s ease;
}

.restaurant-card:hover{
  transform:translateY(-12px) scale(1.02);
  box-shadow:0 20px 45px rgba(0,0,0,.15);
}

/* IMAGE */
.restaurant-card img{
  width:100%;
  height:240px;
  object-fit:cover;
}

/* GRADIENT OVER IMAGE */
.restaurant-card::after{
  content:"";
  position:absolute;
  inset:0;
  background:linear-gradient(180deg,transparent 50%,rgba(0,0,0,.6));
}

/* RATING */
.rating{
  position:absolute;
  top:14px;
  right:14px;
  background:var(--rating);
  color:#fff;
  padding:6px 12px;
  border-radius:999px;
  font-size:12px;
  font-weight:600;
  z-index:2;
}

/* CONTENT */
.card-content{
  position:absolute;
  bottom:0;
  left:0;
  right:0;
  padding:18px;
  color:#fff;
  z-index:2;
}

.card-content h3{
  font-size:18px;
  font-weight:600;
  margin-bottom:6px;
}

.eta{
  font-size:12px;
  opacity:.9;
  display:block;
  margin-bottom:6px;
}

.desc{
  font-size:13px;
  opacity:.85;
  margin-bottom:4px;
}

.location{
  font-size:12px;
  opacity:.7;
}

/* HOVER */
.restaurant-card::before{
  content:"View Menu";
  position:absolute;
  inset:0;
  display:flex;
  align-items:center;
  justify-content:center;
  background:rgba(0,0,0,.55);
  color:#fff;
  font-size:16px;
  font-weight:600;
  opacity:0;
  transition:.3s;
  z-index:3;
}

.restaurant-card:hover::before{
  opacity:1;
}

a{ text-decoration:none; color:inherit; }

/* MOBILE */
@media(max-width:768px){
  .restaurant-container,.page-title{
    padding-left:25px;
    padding-right:25px;
  }
}
</style>
</head>

<body>

<nav class="navbar">
  <div class="logo">🍔 Foodie</div>
  <ul class="nav-links">
    <li><a href="home">Home</a></li>
    <li><a href="cart.jsp">Cart</a></li>
    <li><a href="login.jsp">Login</a></li>
    <li><a href="#">Profile</a></li>
  </ul>
</nav>

<div class="page-title">
  <h2>Nearby Restaurants</h2>
  <p>Curated places you’ll love</p>
</div>

<section class="restaurant-container">

<%
    List<RestaurantModel> allRest =
        (List<RestaurantModel>) request.getAttribute("allRest");

    for (RestaurantModel restaurantModel : allRest) {
%>

<a href="menu?restaurantId=<%= restaurantModel.getRestId() %>">
<div class="restaurant-card">

  <img src="<%= restaurantModel.getImagePath() %>">
  <span class="rating">⭐ <%= restaurantModel.getRating() %></span>

  <div class="card-content">
    <h3><%= restaurantModel.getName() %></h3>
    <span class="eta"><%= restaurantModel.getDeliveryTime() %></span>
    <p class="desc"><%= restaurantModel.getCuisineType() %></p>
    <p class="location">📍 <%= restaurantModel.getAddress() %></p>
  </div>

</div>
</a>

<%
    }
%>

</section>

</body>
</html>
