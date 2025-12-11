package com.tap.Serverlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;

import com.tap.Dao.Orderdao;
import com.tap.DaoImpl.OrderDaoImpl;
import com.tap.DaoImpl.OrderitemsDaoImpl;
import com.tap.Module.Cart;
import com.tap.Module.Cartitem;
import com.tap.Module.Order;
import com.tap.Module.Orderitems;
import com.tap.Module.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/checkout")
public class OrderServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String address=req.getParameter("address");
		String paymentType=req.getParameter("paymentType");
		HttpSession session=req.getSession();
//		System.out.println("OrderServlet: session id = " + session.getId());
//		System.out.println("OrderServlet: user in session = " + session.getAttribute("user"));
		Cart cart=(Cart) session.getAttribute("cart");
		User user=(User)session.getAttribute("user");
		if(user==null)
		{
			resp.sendRedirect("Login.html");
		}
		else if(cart!=null&&user!=null&&!cart.getItems().isEmpty())
		{
			int userid=user.getUserid();
			int restaurantid=(int)session.getAttribute("restaurantid");
			Timestamp date=new Timestamp(System.currentTimeMillis());
			String status="delivering";
			int total=0;
			for(Cartitem item: cart.getItems())
			{
			total+=item.getPrice()*item.getQty();
			}
			
			Order order=new Order(date,restaurantid,userid,total,paymentType,status,address);
			OrderDaoImpl impl=new OrderDaoImpl();
			int orderid=impl.addOrder(order);
			for(Cartitem item: cart.getItems())
			{
			int itemid=item.getId();
			int price=item.getPrice();
			int qty=item.getQty();
			int totalprice=price*qty;
			Orderitems orderitems=new Orderitems(orderid,itemid,totalprice,qty);
			OrderitemsDaoImpl orderitemsdaoimpl=new OrderitemsDaoImpl();
			orderitemsdaoimpl.addOrderitems(orderitems);
			}
			resp.sendRedirect("order.jsp");
			
		}
		else
		{
			resp.sendRedirect("cart.jsp");
		}
		
	}
	

}
