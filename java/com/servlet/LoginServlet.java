package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

import com.dao.UserDao;
import com.model.Users;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		Users users=new Users(email,password);
		UserDao userdao=new UserDao();
			//userdao.saveUser(users);
		boolean isValid=userdao.validateusers(users);
		if(isValid) {
			HttpSession session=request.getSession();
			session.setAttribute("email", users.getEmail());
		RequestDispatcher requestdispatcher=request.getRequestDispatcher("/employees");
		requestdispatcher.forward(request, response);
		}
		else {
			RequestDispatcher requestdispatcher=request.getRequestDispatcher("index.html");
			requestdispatcher.forward(request, response);
			System.out.println("eneter valid password");
		}
	}

}
