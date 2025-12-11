<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.tap.Module.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Checkout</title>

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

/* CHECKOUT CARD */
.checkout-wrapper{
    min-height:calc(100vh - 80px);
    display:flex;
    justify-content:center;
    align-items:flex-start;
}
.checkout-card{
    width:100%;
    max-width:480px;
    background:#fff;
    border-radius:12px;
    padding:25px 20px;
    box-shadow:0 4px 10px rgba(0,0,0,0.08);
}
.checkout-card h2{
    text-align:center;
    margin-bottom:20px;
    color:#333;
}
.form-group{
    margin-bottom:15px;
}
label{
    display:block;
    margin-bottom:6px;
    font-weight:600;
    color:#333;
    font-size:14px;
}
textarea,
select{
    width:100%;
    padding:8px 10px;
    border-radius:6px;
    border:1px solid #ccc;
    font-size:14px;
    resize:vertical;
}
.checkout-btn{
    width:100%;
    margin-top:10px;
}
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

  <div class="checkout-wrapper">
    <div class="checkout-card">
      <h2>Checkout</h2>

      <!-- Checkout form -->
      <!-- Change action="checkout" to your servlet mapping if different -->
      <form action="checkout" method="post">
        <!-- Address -->
        <div class="form-group">
          <label for="address">Delivery Address</label>
          <textarea id="address" name="address" rows="3" required
                    placeholder="House / Flat No, Street, Area, City, Pincode"></textarea>
        </div>

        <!-- Payment Type: cards only -->
        <div class="form-group">
          <label for="paymentType">Payment Type</label>
          <select id="paymentType" name="paymentType" required>
            <option value="" disabled selected>Select card type</option>
            <option value="creditCard">Credit Card</option>
            <option value="debitCard">Debit Card</option>
            <option value="prepaidCard">Prepaid Card</option>
          </select>
        </div>

       <button type="submit" class="nav-btn checkout-btn">Place Order</button>
      </form>

    </div>
  </div>
</div>

</body>
</html>