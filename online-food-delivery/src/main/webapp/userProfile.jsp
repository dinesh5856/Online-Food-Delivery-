<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.Module.User" %>
<%@ page import="com.tap.DaoImpl.UserDaoImpl" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>User Profile</title>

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

/* CONTAINER (same pattern as menu/cart pages) */
.container{
    width:90%;
    max-width:1100px;
    margin:auto;
    padding:30px 0;
}

/* PROFILE CARD – styled similar to your cards */
.profile-card{
    background:#fff;
    border-radius:12px;
    padding:25px 20px;
    box-shadow:0 4px 10px rgba(0,0,0,0.08);
    max-width:500px;
    margin:40px auto 0;
}
.profile-title{
    font-size:24px;
    font-weight:700;
    text-align:center;
    margin-bottom:15px;
    color:#333;
}
.profile-subtitle{
    text-align:center;
    font-size:14px;
    color:#666;
    margin-bottom:20px;
}
.profile-field{
    margin-bottom:10px;
    font-size:16px;
}
.profile-label{
    font-weight:600;
    color:#555;
}
.profile-value{
    margin-left:5px;
    color:#222;
}
</style>
</head>
<body>

<%
    User user = (User) session.getAttribute("userbyemail");
    if (user == null) {
        // not logged in, go to login page
        response.sendRedirect("Login.html");
        return;
    }
%>

<!-- NAVBAR -->
<div class="navbar">
  <div class="logo">FoodFast</div>
  <div class="nav-links">
     <a href="welcome">Home</a>
    <a href="#">Offers</a>
    <a href="#">Help</a>

    <%
    String userPro = (String) session.getAttribute("email");
        // If user is in session, show user button instead of Sign In
        if (userPro != null) {
    %>
        <a href="userProfile.jsp" class="nav-btn">
            <%= userPro.toUpperCase() %>
        </a>
         <form action="logout" method="get" style="display:inline;">
          <button type="submit" class="nav-btn" style="background:#e53935; margin-left:8px;">
            Logout
          </button>
        </form>
        
    <%
        } else {
    %>
        <a href="Login.html"><button class="nav-btn">Sign In</button></a>
    <%
        }
    %>
  </div>
</div>
<%
String email =(String)session.getAttribute("email");
UserDaoImpl impl=new UserDaoImpl();
User userbyemail=impl.getUserByEmail(email);
%>
<div class="container">
  <div class="profile-card">
    <div class="profile-title">
      WELCOME&nbsp;<%= userbyemail.getUsername()%>
    </div>
    <div class="profile-subtitle">
      Here are your account details.
    </div>
    <div class="profile-field">
      <span class="profile-label">Name:</span>
      <span class="profile-value"><%= userbyemail.getUsername() %></span>
    </div>

    <div class="profile-field">
      <span class="profile-label">Email:</span>
      <span class="profile-value"><%= userbyemail.getUseremail() %></span>
    </div>

    <div class="profile-field">
      <span class="profile-label">Mobile:</span>
      <span class="profile-value"><%= userbyemail.getNumber()%></span>
    </div>

    <div class="profile-field">
      <span class="profile-label">Address:</span>
      <span class="profile-value"><%= userbyemail.getAddress() %></span>
    </div>

    <div class="profile-field">
      <span class="profile-label">Role:</span>
      <span class="profile-value"><%= userbyemail.getRole() %></span>
    </div>
  </div>
</div>


</body>
</html>