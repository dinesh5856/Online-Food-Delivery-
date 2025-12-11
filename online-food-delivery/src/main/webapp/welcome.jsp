<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="java.util.List,com.tap.Module.Restaurant,com.tap.Module.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Online Food Delivery Homepage</title>
<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
  }
  a{
   text-decoration: none;
   }
  body{
    margin:0;
    font-family:Arial, sans-serif;
    background:#f6f6f6;
  }
  /* NAVBAR */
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

  /* RESTAURANT SECTION */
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
  .grid{
    display:grid;
    grid-template-columns:repeat(auto-fill,minmax(260px,1fr));
    gap:20px;
  }
  .card{
    background:#fff;
    border-radius:12px;
    overflow:hidden;
    box-shadow:0 4px 10px rgba(0,0,0,0.08);
    transition:0.2s ease-in-out;
  }
  .card:hover{
    transform:translateY(-5px);
  }
  .card img{
    width:100%;
    height:160px;
    object-fit:cover;
  }
  .card-body{
    padding:15px;
  }
  .card-title{
    font-size:18px;
    font-weight:700;
  }
  .meta{
    color:#666;
    margin-top:4px;
    font-size:14px;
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
  .footer-row{
    margin-top:10px;
    display:flex;
    justify-content:space-between;
    align-items:center;
  }
  .btn{
    background:#fc8019;
    border:none;
    padding:6px 10px;
    color:white;
    border-radius:8px;
    cursor:pointer;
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
     <a href="cart.jsp
     ">Cart</a>
   <%
   String user = (String) session.getAttribute("userName");
        if (user != null) {
    %>
        <a href="userProfile" class="nav-btn">
            <%= user.toUpperCase()%>
        </a>
    <%
        } else {
    %>
        <a href="Login.html"><button class="nav-btn">Sign In</button></a>
    <%
        }
    %>
  </div>
</div>
<!-- NAVBAR -->
<div class="search-bar" style="width:100%; background:#fff; padding:15px 5%; display:flex; justify-content:center; box-shadow:0 2px 6px rgba(0,0,0,0.08);">
<input type="text" placeholder="Search for restaurants or dishes" style="width:100%; max-width:600px; padding:12px 15px; border:1px solid #ccc; border-radius:8px; font-size:16px;">
</div>
<%
    User userName = (User) session.getAttribute("userbyemail");
    if (userName != null) {
%>
    <h1 style="text-align:center; margin-top:20px; font-size:40px; color:#333;">
         <%= userName.getUsername().toUpperCase() %>&nbsp;&nbsp;&nbsp; WELCOME BACK
    </h1>
<%
    }
%>
<!-- RESTAURANT LIST -->
<div class="container">
  <h2>Restaurants Near You</h2>
  <div class="grid">
	<%
	List<Restaurant>restuarant=(List<Restaurant>)request.getAttribute("restuarant");
	for(Restaurant r :restuarant)
	{
		%>
    <!-- Card 1 -->
    <div class="card">
      <a href="menu?id=<%= r.getRestaurantid() %>">
       
        <img src="<%=r.getRestaurantImageURL() %>" alt="loading images">
    </a>
      <div class="card-body">
        <div class="card-title"><%= r.getRestaurantname() %></div>
        <div class="meta">Address:  <%=r.getRestaurantaddress() %></div>
         <div class="meta">Description:  <%=r.getDescription() %></div>
          <div class="meta"><%=r.getIsActive() %></div>
        <div class="rating"><%= r.getRestaurantrating() %> ★</div>
        <div class="footer-row">
          <span class="meta"><%=r.getRestaurantdeliverytime() %> mins</span>
         <a href="menu?id=<%= r.getRestaurantid() %>"> <button class="btn">View Menu</button></a>
        </div> </a>
      </div>
    </div>
    <%
	}
%>
  </div>
</div>

<footer style="background:#fff; padding:40px 5%; margin-top:40px; box-shadow:0 -2px 6px rgba(0,0,0,0.1);">
<div style="max-width:1200px; margin:auto; display:grid; grid-template-columns:repeat(auto-fit,minmax(200px,1fr)); gap:20px;">
<div>
<h3 style="color:#333; margin-bottom:10px;">FoodFast</h3>
<p style="color:#777; font-size:14px;">The fastest way to get your food delivered.</p>
</div>
<div>
<h4 style="margin-bottom:10px; color:#333;">Company</h4>
<p style="color:#777; font-size:14px;">About</p>
<p style="color:#777; font-size:14px;">Careers</p>
<p style="color:#777; font-size:14px;">Team</p>
</div>
<div>
<h4 style="margin-bottom:10px; color:#333;">Help</h4>
<p style="color:#777; font-size:14px;">FAQs</p>
<p style="color:#777; font-size:14px;">Customer Support</p>
<p style="color:#777; font-size:14px;">Partner Support</p>
</div>
<div>
<h4 style="margin-bottom:10px; color:#333;">Legal</h4>
<p style="color:#777; font-size:14px;">Terms & Conditions</p>
<p style="color:#777; font-size:14px;">Privacy Policy</p>
<p style="color:#777; font-size:14px;">Cookie Policy</p>
</div>
</div>
<p style="text-align:center; margin-top:25px; color:#aaa; font-size:14px;">© 2025 FoodFast. All Rights Reserved.</p>
</footer>

</body>
</html>