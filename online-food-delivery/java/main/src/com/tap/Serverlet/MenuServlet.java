package com.tap.Serverlet;

import java.io.IOException;
import java.util.List;

import com.tap.DaoImpl.MenuDaoImpl;
import com.tap.DaoImpl.UserDaoImpl;
import com.tap.Module.Menu;
import com.tap.Module.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/menu")
public class MenuServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException { 
		  int restaurantId = Integer.parseInt(req.getParameter("id"));
		//System.out.print(restaurantId);
		MenuDaoImpl menu=new MenuDaoImpl();
		HttpSession session = req.getSession();
		String email = (String) session.getAttribute("userName"); 
		UserDaoImpl impl=new UserDaoImpl(); // <-- this works
		User userbyemail = impl.getUserByEmail(email);
		req.setAttribute("userbyemail", userbyemail);             // <-- REQUEST attribute
		List<Menu> menulist=menu.getMemubyrestaurant(restaurantId);
		req.setAttribute("menulist", menulist); 
		RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp); 
		
		
	}
	


}
