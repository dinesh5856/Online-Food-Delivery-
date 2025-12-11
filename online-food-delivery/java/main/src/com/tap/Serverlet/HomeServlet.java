package com.tap.Serverlet;

import java.io.IOException;
import java.util.List;

import com.tap.DaoImpl.RestuarantDaoImpl;
import com.tap.DaoImpl.UserDaoImpl;
import com.tap.Module.Restaurant;
import com.tap.Module.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/welcome")
public class HomeServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException { 
		HttpSession session=req.getSession();
		String email = (String) session.getAttribute("userName"); 
		UserDaoImpl impl=new UserDaoImpl(); // <-- this works
		User userbyemail = impl.getUserByEmail(email);
		req.setAttribute("userbyemail", userbyemail);
		RestuarantDaoImpl restuarantdaoimpl= new RestuarantDaoImpl(); 
		List<Restaurant>allrestuarant=restuarantdaoimpl.getAllRestaurant(); 
		req.setAttribute("restuarant", allrestuarant); 
//		for(Restaurant r:allrestuarant)
//		{
//			System.out.println(r.getRestaurantImageURL());
//		}
	RequestDispatcher rd=req.getRequestDispatcher("welcome.jsp");
	rd.forward(req, resp); 
	}

}
