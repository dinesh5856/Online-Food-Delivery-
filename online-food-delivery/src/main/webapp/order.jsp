<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.tap.Module.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Order Placed</title>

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

/* NAVBAR (same as other pages) */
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

/* CONTAINER */
.container{
    width:90%;
    max-width:1100px;
    margin:auto;
    padding:30px 0;
}

/* ORDER CONFIRMATION LAYOUT */
.order-wrapper{
    display:flex;
    flex-wrap:wrap;
    gap:20px;
    margin-top:20px;
}
.order-left{
    flex:1 1 320px;
    background:#fff;
    border-radius:12px;
    padding:20px;
    box-shadow:0 4px 10px rgba(0,0,0,0.08);
}
.order-right{
    flex:1 1 320px;
    background:#fff;
    border-radius:12px;
    padding:0;
    box-shadow:0 4px 10px rgba(0,0,0,0.08);
    overflow:hidden;
}
.order-status-title{
    font-size:22px;
    font-weight:700;
    margin-bottom:8px;
    color:#333;
}
.order-subtitle{
    font-size:15px;
    color:#555;
    margin-bottom:15px;
}
.eta{
    font-size:18px;
    font-weight:700;
    color:#02a552;
    margin-bottom:5px;
}
.eta-sub{
    font-size:13px;
    color:#777;
    margin-bottom:20px;
}

/* PROGRESS STEPS */
.progress{
    margin:20px 0;
}
.progress-step{
    display:flex;
    align-items:flex-start;
    margin-bottom:12px;
}
.step-icon{
    width:16px;
    height:16px;
    border-radius:50%;
    background:#02a552;
    margin-right:10px;
    margin-top:3px;
}
.step-icon.pending{
    background:#ccc;
}
.step-text{
    font-size:14px;
    color:#333;
}

/* INFO BOX */
.info-box{
    margin-top:15px;
    padding:12px;
    border-radius:8px;
    background:#f9f9f9;
    font-size:13px;
    color:#555;
}

/* MAP CARD */
.map-header{
    padding:12px 16px;
    border-bottom:1px solid #eee;
}
.map-title{
    font-size:16px;
    font-weight:600;
    color:#333;
}
.map-subtitle{
    font-size:13px;
    color:#777;
    margin-top:3px;
}
.map-body{
    width:100%;
    height:260px;
    background:#ddd;
    /* placeholder map image */
    background-image:url('https://images.unsplash.com/photo-1509099863731-ef4bff19e808?auto=format&fit=crop&w=900&q=80');
    background-size:cover;
    background-position:center;
}
.map-footer{
    padding:10px 16px;
    border-top:1px solid #eee;
    font-size:13px;
    color:#555;
}

/* BACK / HOME BUTTONS */
.actions{
    margin-top:20px;
    display:flex;
    gap:10px;
}
.actions a{
    text-decoration:none;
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
  <h2>Order Placed</h2>

  <div class="order-wrapper">
    <!-- LEFT: STATUS & DETAILS -->
    <div class="order-left">
      <div class="order-status-title">Your order is confirmed!</div>
      <div class="order-subtitle">
        Sit back and relax while we get your food ready.
      </div>

      <div class="eta">Delivery in ~30–40 mins</div>
      <div class="eta-sub">We’ll update the status as your order moves.</div>

      <!-- Simple progress indicator -->
      <div class="progress">
        <div class="progress-step">
          <div class="step-icon"></div>
          <div class="step-text">Order confirmed</div>
        </div>
        <div class="progress-step">
          <div class="step-icon"></div>
          <div class="step-text">Restaurant is preparing your food</div>
        </div>
        <div class="progress-step">
          <div class="step-icon pending"></div>
          <div class="step-text">Delivery partner is on the way</div>
        </div>
        <div class="progress-step">
          <div class="step-icon pending"></div>
          <div class="step-text">Order delivered</div>
        </div>
      </div>

      <div class="info-box">
        <strong>Tip:</strong> Keep your phone nearby. The delivery partner may call
        if they need help finding your address.
      </div>

      <div class="actions">
        <a href="welcome"><button class="nav-btn">Go to Home</button></a>
       
      </div>
    </div>

    <!-- RIGHT: MAP / LOCATION CARD -->
    <div class="order-right">
      <div class="map-header">
        <div class="map-title">Order is on its way</div>
        <div class="map-subtitle">Tracking will be available once picked up</div>
      </div>
      <div class="map-body"></div>
      <div class="map-footer">
        Your food will be delivered to your saved address.  
        You can update the address in your profile for future orders.
      </div>
    </div>
  </div>
</div>

</body>
</html>