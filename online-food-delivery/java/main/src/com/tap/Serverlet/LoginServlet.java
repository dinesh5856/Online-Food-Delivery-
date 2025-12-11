package com.tap.Serverlet;

import java.io.IOException;

import com.tap.DaoImpl.UserDaoImpl;
import com.tap.Module.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserDaoImpl dao = new UserDaoImpl();
        boolean valid = dao.verifyUser(email, password);
        HttpSession session = req.getSession();
        if (valid) {
            User user = dao.getUserByEmail(email);

           
            session.setAttribute("user", user);
            session.setAttribute("userName", email);
           
			User userbyemail=dao.getUserByEmail(email);
			session.setAttribute("userbyemail",userbyemail); 
//            System.out.print(user);

            resp.sendRedirect(req.getContextPath() + "/welcome");
        } else {
            resp.getWriter().println("Invalid email or password!");
        }
    }
}
