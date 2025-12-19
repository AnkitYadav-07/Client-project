
package com.flipr.controller;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
        String u = req.getParameter("username");
        String p = req.getParameter("password");
        if("admin".equals(u) && "admin123".equals(p)) {
            res.sendRedirect("admin/dashboard.jsp");
        } else {
            res.getWriter().print("Invalid Login");
        }
    }
}
