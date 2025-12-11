<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*,com.tap.Module.Cart,com.tap.Module.Cartitem,com.tap.Module.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Your Cart</title>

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

/* CONTAINER & CARDS */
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
    transform:translateY(-3px);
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
.cart-total{
    margin-top:20px;
    font-size:18px;
    font-weight:bold;
}
.empty-text{
    font-size:16px;
    color:#666;
    margin-top:10px;
}
.menu-btn.small{
    margin-top:0;
    padding:5px 10px;
    font-size:13px;
}

/* checkout button wrapper */
.checkout-wrapper{
    margin-top:20px;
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

  <h2>Your Cart</h2>

  <%
      Cart cart = (Cart) session.getAttribute("cart");
      if (cart == null || cart.getItems() == null || cart.getItems().isEmpty()) {
  %>
      <p class="empty-text">Your cart is empty.</p>
  <%
      } else {
  %>

  <div class="menu-grid">
    <%
        for (Cartitem item : cart.getItems()) {
            double subtotal = item.getPrice() * item.getQty();
    %>
      <div class="menu-card">
        <div class="menu-body">
          <div class="menu-title"><%= item.getName() %></div>

          <!-- Quantity display -->
          <div class="menu-desc">Quantity: <%= item.getQty() %></div>

          <!-- - and + buttons using separate forms -->
          <div style="margin-top:8px; display:flex; gap:8px;">

            <!-- MINUS: qty - 1 -->
            <form action="cart" method="get" style="display:inline;">
              <input type="hidden" name="menuid" value="<%= item.getId() %>">
               <input type="hidden" name="restaurantid" value="<%= session.getAttribute("restaurantid") %>">
              <input type="hidden" name="action" value="update">
              <input type="hidden" name="qty" value="<%= item.getQty() - 1 %>">
              <button type="submit" class="menu-btn small"
                      <%= (item.getQty() <= 1 ? "disabled" : "") %>>
                -
              </button>
            </form>

            <!-- PLUS: qty + 1 -->
            <form action="cart" method="get" style="display:inline;">
              <input type="hidden" name="menuid" value="<%= item.getId() %>">
                <input type="hidden" name="restaurantid" value="<%= session.getAttribute("restaurantid") %>">
              <input type="hidden" name="action" value="update">
              <input type="hidden" name="qty" value="<%= item.getQty() + 1 %>">
              <button type="submit" class="menu-btn small">+</button>
            </form>

          </div>

          <!-- PRICE LINE -->
          <div class="menu-price">
            ₹ <%= item.getPrice() %> × <%= item.getQty() %> = ₹ <%= subtotal %>
          </div>

          <div style="margin-top:10px;">
            <!-- REMOVE ITEM FORM -->
            <form action="cart" method="get">
              <input type="hidden" name="menuid" value="<%= item.getId() %>">
                <input type="hidden" name="restaurantid" value="<%= session.getAttribute("restaurantid") %>">
              <input type="hidden" name="action" value="delete">
              <button type="submit" class="menu-btn" 
                      style="background:#e53935; width:100%;">Remove</button>
            </form>
          </div>
        </div>
      </div>
    <%
        } // end for
    %>
  </div>

  <div class="cart-total">
    Total: ₹ <%= cart.getTotalPrice() %>
  </div>

  <!-- CHECKOUT BUTTON -->
  <div class="checkout-wrapper">
    <!-- change 'checkout' to your actual servlet/JSP when you create it -->
    <form action="checkout.jsp" >
      <button type="submit" class="menu-btn" style="width:100%; margin-top:10px;">
        Checkout
      </button>
    </form>
  </div>

  <%
      } // end else
  %>

</div>

</body>
</html>