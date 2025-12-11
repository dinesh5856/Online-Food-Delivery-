package com.tap.Serverlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.DaoImpl.UserDaoImpl;
import com.tap.Module.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/callingRegisterServLet")
public class RegisterServLet extends HttpServlet {
	 @Override
	 protected void service(HttpServletRequest req,HttpServletResponse repo) throws IOException
	 {
	

		 String name=req.getParameter("name");
		 	String email=req.getParameter("email");
		 	String number=req.getParameter("number");
		 	String password=req.getParameter("password");
		 	String address=req.getParameter("address");
		 	String role=req.getParameter("role");
		 	PrintWriter out=repo.getWriter();
//		 	 out.print("hello world"+name);
//		 	out.println(name);
//		 	out.println(email);
//		 	out.println(password);
//		 	out.println(address);
//		 	out.println(role);
		 	User user=new User(name,email,number,password,address,role);
		 	UserDaoImpl imp=new UserDaoImpl();
		 	 int res=imp.addUser(user);
		 	
		 	if(res==1)
		 		
		 	{
		 		
		 		out.println("hey "+name+" your registration is completed");
		 		repo.sendRedirect("Login.html");
		 	}
		 	else
		 	{
		 		 out.println("Registration failed. Please try again.");
		 	}
		 	
	 }

	
	 
}
