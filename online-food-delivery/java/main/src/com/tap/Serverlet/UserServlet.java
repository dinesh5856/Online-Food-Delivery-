package com.tap.Serverlet;

import java.io.IOException;

import com.tap.DaoImpl.UserDaoImpl;
import com.tap.Module.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/userProfile")
public class UserServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		String email =(String)session.getAttribute("userName");
			UserDaoImpl impl=new UserDaoImpl();
			User userbyemail=impl.getUserByEmail(email);
			session.setAttribute("userbyemail",userbyemail); 
			session.setAttribute("email", email);
			System.out.print(userbyemail);
			RequestDispatcher rd=req.getRequestDispatcher("userProfile.jsp");
			rd.forward(req, resp); 
			
	}

	

}
