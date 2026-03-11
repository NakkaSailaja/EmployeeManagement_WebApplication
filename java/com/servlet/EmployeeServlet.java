package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.dao.EmployeesDao;
import com.model.Employees;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
       
    
    	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    		EmployeesDao empdao=new EmployeesDao();
    		try {
				List<Employees>allemp=empdao.getAllEmployees();
				request.setAttribute("emplist",allemp);
				RequestDispatcher requestdispatcher=request.getRequestDispatcher("employees.jsp");
				requestdispatcher.forward(request, response);
			} catch (Exception e) {
				e.printStackTrace();
			}
	}

	
}
