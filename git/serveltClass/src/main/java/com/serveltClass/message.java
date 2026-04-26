package com.serveltClass;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class message extends HttpServlet {

    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        int n1 = Integer.parseInt(req.getParameter("num1"));
        int n2 = Integer.parseInt(req.getParameter("num2"));

        int sum = n1 + n2;

        req.setAttribute("result", sum);

        RequestDispatcher rd = req.getRequestDispatcher("add");
        rd.forward(req, res);
    }
}