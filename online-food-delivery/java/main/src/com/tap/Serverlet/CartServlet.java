package com.tap.Serverlet;

import java.io.IOException;

import com.tap.DaoImpl.MenuDaoImpl;
import com.tap.Module.Cart;
import com.tap.Module.Cartitem;
import com.tap.Module.Menu;
import com.tap.Module.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/cart")
public class CartServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException {
	
		HttpSession session=req.getSession();
		Cart cart=(Cart)session.getAttribute("cart");
		
		int newrestaurantid=Integer.parseInt(req.getParameter("restaurantid"));
		Integer oldrestaurantid=(Integer)session.getAttribute("restaurantid");
		if (cart == null || oldrestaurantid == null || newrestaurantid != oldrestaurantid) {
            cart = new Cart();                      
            session.setAttribute("cart", cart);    
            session.setAttribute("restaurantid", newrestaurantid);
        }
		String action=req.getParameter("action");
		if(action.equals("add"))
		{
			addItems(req,cart);
			System.out.print("your code is correct");
		}
		else if(action.equals("update"))
		{
			upadateItems(req,cart);
		}
		else if(action.equals("delete"))
		{
			deleteItems(req,cart);
		}
		resp.sendRedirect("cart.jsp");
	}

	private void deleteItems(HttpServletRequest req, Cart cart) {
		int id=Integer.parseInt(req.getParameter("menuid"));
		cart.remove(id);
		
	}

	private void upadateItems(HttpServletRequest req, Cart cart) {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("menuid"));
		int qty=Integer.parseInt(req.getParameter("qty"));
		cart.update(id,qty);
		
		
	}

	private void addItems(HttpServletRequest req, Cart cart) {
		// TODO Auto-generated method stub

		int id=Integer.parseInt(req.getParameter("menuid"));
		int qty=Integer.parseInt(req.getParameter("qty"));
		MenuDaoImpl menu=new MenuDaoImpl();
		Menu menuitems=menu.getMemu(id);
		if(menuitems!=null)
		{
			
			int menuid=menuitems.getMenuid();
			int price =menuitems.getPrice();
			String name=menuitems.getMenuname();
			Cartitem item=new Cartitem(menuid,name,price,qty);
			cart.add(item);

	        
		}
		
	}

}
