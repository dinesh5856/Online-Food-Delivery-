<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@page import="java.util.List,com.tap.Module.Menu,com.tap.Module.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Restaurant Menu</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
}
body{
    font-family:Arial, sans-serif;
    background:#f6f6f6;
}

/* NAVBAR (same as before) */
.navbar{
    width:100%;
    background:#ffffff;
    padding:15px 40px;
    display:flex;
    align-items:center;
    justify-content:space-between;
    box-shadow:0 2px 6px rgba(0,0,0,0.1);
    position:sticky;
    top:0;
    z-index:10;
}
.navbar .logo{
    font-size:26px;
    font-weight:700;
    color:#fc8019;
}
.nav-links{
    display:flex;
    align-items:center;
    gap:25px;
    font-size:16px;
}
.nav-links a{
    text-decoration:none;
    color:#333;
}
.nav-btn{
    background:#fc8019;
    padding:8px 16px;
    border-radius:6px;
    color:white;
    border:none;
    cursor:pointer;
    font-weight:600;
}

/* MENU SECTION */
.container{
    width:90%;
    max-width:1100px;
    margin:auto;
    padding:30px 0;
}
h2{
    margin-bottom:20px;
    color:#333;
}
.menu-grid{
    display:grid;
    grid-template-columns:repeat(auto-fill,minmax(260px,1fr));
    gap:20px;
}
.menu-card{
    background:#fff;
    border-radius:12px;
    overflow:hidden;
    box-shadow:0 4px 10px rgba(0,0,0,0.08);
    transition:0.2s;
}
.menu-card:hover{
    transform:translateY(-5px);
}
.menu-card img{
    width:100%;
    height:160px;
    object-fit:cover;
}
.menu-body{
    padding:15px;
}
.menu-title{
    font-size:18px;
    font-weight:700;
}
.menu-desc{
    color:#666;
    font-size:14px;
    margin-top:4px;
}
.menu-price{
    font-size:17px;
    font-weight:700;
    margin-top:10px;
    color:#333;
}
.menu-btn{
    margin-top:12px;
    background:#fc8019;
    padding:7px 12px;
    border:none;
    border-radius:8px;
    color:white;
    cursor:pointer;
    font-weight:600;
    width:100%;
}

/* BACK BUTTON */
.back-btn{
    margin-bottom:25px;
    padding:8px 14px;
    background:#fc8019;
    color:white;
    border:none;
    border-radius:6px;
    cursor:pointer;
    font-weight:600;
}
.rating{
    margin-top:8px;
    display:inline-block;
    background:#02a552;
    color:white;
    padding:5px 8px;
    border-radius:6px;
    font-size:13px;
    font-weight:600;
  }
</style>
</head>
<body>

<!-- NAVBAR -->
<div class="navbar">
  <div class="logo">FoodFast</div>
  <div class="nav-links">
    <a href="welcome">Home</a>
    <a href="#">Offers</a>
    <a href="#">Help</a>
    <%
    User user = (User) session.getAttribute("userbyemail");
    if (user == null) {
    	%>
    	<a href="Login.html"><button class="nav-btn">Sign In</button></a>
    	<%
    }
    else
    {
    	%>
    	<a href="userProfile" class="nav-btn">
            <%=user.getUsername().toUpperCase()%>
        </a>
    	<% 
    }
%>
    
   
  </div>
</div>

<div class="container">

<button onclick="history.back()" class="back-btn">← Back</button>

<h2>Menu Items</h2>

<div class="menu-grid">

<%
List<Menu> menuList = (List<Menu>) request.getAttribute("menulist");
for(Menu m : menuList){
%>

<!-- MENU CARD -->
<div class="menu-card">
  <img src="<%=m.getImageURl() %>" alt="Item">
  <div class="menu-body">
    <div class="menu-title"><%=m.getMenuname() %></div>
     <div class="rating"><%= m.getRating() %> ★</div>
    <div class="menu-desc"><%=m.getIsAvailable() %></div>
    <div class="menu-desc"><%=m.getDecrption() %></div>
    <div class="menu-price">₹ <%= m.getPrice() %></div>
  <form action="cart" >
      <input type="hidden" name="menuid" value="<%= m.getMenuid() %>">
      <input type="hidden" name="restaurantid" value="<%= m.getResturantid() %>">
      <input type="hidden" name="qty" value="1" min="1" style="width:60px; margin-top:8px;">
      <input type="hidden" name="action" value="add">
      <button type="submit" class="menu-btn">Add to Cart</button>
    </form>
  </div>
</div>

<%
}
%>

</div>
</div>

</body>
</html>
