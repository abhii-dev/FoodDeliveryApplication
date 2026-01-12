<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="java.util.List, com.jdbc.model.RestaurantModel" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Foodie | Restaurants</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">

<style>
*{
  margin:0;
  padding:0;
  box-sizing:border-box;
  font-family:'Poppins',sans-serif;
}

body{
  background:linear-gradient(180deg,#fafafa,#f1f1f1);
}

/* NAVBAR */
.navbar{
  position:sticky;
  top:0;
  z-index:1000;
  background:#ffffff;
  padding:15px 50px;
  display:flex;
  justify-content:space-between;
  align-items:center;
  box-shadow:0 4px 18px rgba(0,0,0,0.08);
}

.logo{
  font-size:24px;
  font-weight:600;
  background:linear-gradient(90deg,#ff5a5f,#ff8a00);
  -webkit-background-clip:text;
  -webkit-text-fill-color:transparent;
}

.nav-links{
  list-style:none;
  display:flex;
  gap:28px;
}

.nav-links a{
  text-decoration:none;
  color:#333;
  font-weight:500;
}

.nav-links a:hover{
  color:#ff5a5f;
}

/* HEADER */
.header{
  padding:50px 20px 20px;
  text-align:center;
}

.header h1{
  font-size:34px;
  margin-bottom:10px;
}

.header p{
  color:#777;
  font-size:15px;
}

/* GRID */
.restaurant-container{
  padding:40px 60px;
  display:grid;
  grid-template-columns:repeat(auto-fill,minmax(260px,1fr));
  gap:30px;
}

/* CARD */
.restaurant-card{
  background:rgba(255,255,255,0.9);
  border-radius:18px;
  overflow:hidden;
  box-shadow:0 10px 30px rgba(0,0,0,0.08);
  transition:all .35s ease;
  cursor:pointer;
}

.restaurant-card:hover{
  transform:translateY(-10px);
  box-shadow:0 20px 45px rgba(0,0,0,0.15);
}

.restaurant-card img{
  width:100%;
  height:170px;
  object-fit:cover;
  transition:transform .4s ease;
}

.restaurant-card:hover img{
  transform:scale(1.08);
}

.card-content{
  padding:16px;
}

.card-content h3{
  font-size:18px;
  margin-bottom:6px;
}

.badges{
  display:flex;
  justify-content:space-between;
  align-items:center;
  margin-bottom:10px;
}

.rating{
  background:#1c9c5e;
  color:#fff;
  padding:4px 8px;
  border-radius:6px;
  font-size:13px;
}

.eta{
  font-size:13px;
  color:#555;
}

.desc{
  font-size:14px;
  color:#666;
  margin-bottom:8px;
}

.location{
  font-size:13px;
  color:#888;
}


/* RESPONSIVE */
@media(max-width:768px){
  .navbar{padding:15px 20px}
  .restaurant-container{padding:25px}
}
</style>
</head>

<body>

<nav class="navbar">
  <div class="logo">🍔 Foodie</div>
  <ul class="nav-links">
    <li><a href="cart.jsp">Cart</a></li>
    <li><a href="login.jsp">Login</a></li>
    <li><a href="#">Profile</a></li>
  </ul>
</nav>

<header class="header">
  <h1>Discover Restaurants Near You</h1>
  <p>Craving something? We’ve got you covered.</p>
</header>

<section class="restaurant-container">
<%
    List<RestaurantModel> allRest =
        (List<RestaurantModel>) request.getAttribute("allRest");

    for (RestaurantModel restaurantModel : allRest) {
%>


<a href="menu?restaurantId=<%= restaurantModel.getRestId() %>">

<div class="restaurant-card">
    <img src="<%= restaurantModel.getImagePath() %>">

    <div class="card-content">
        <h3><%= restaurantModel.getName() %></h3>

        <div class="badges">
            <span class="rating">⭐ <%= restaurantModel.getRating() %></span>
            <span class="eta"><%= restaurantModel.getDeliveryTime() %></span>
        </div>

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
