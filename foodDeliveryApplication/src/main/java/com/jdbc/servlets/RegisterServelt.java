package com.jdbc.servlets;

import java.io.IOException;

import com.jdbc.daoImp.UserDaoImp;
import com.jdbc.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServelt extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	System.out.println("Register servlet hit");

        try {
            String name = req.getParameter("name");
            String email = req.getParameter("email");
            long phone = Long.parseLong(req.getParameter("phone"));
            String password = req.getParameter("password");
            String address = req.getParameter("city");

            UserDaoImp userDaoImp = new UserDaoImp();
            UserModel exists = userDaoImp.getUserByEmail(email);

            if (exists != null) {
                req.setAttribute("userExists", "UserExists");
                RequestDispatcher rd = req.getRequestDispatcher("Register.jsp");
                rd.forward(req, resp);
                return;

            } else {
                UserModel user = new UserModel(name, email, password, phone, address);
                userDaoImp.add(user);
                resp.sendRedirect("login.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
