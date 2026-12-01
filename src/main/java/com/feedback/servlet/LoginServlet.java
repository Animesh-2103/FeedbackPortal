package com.feedback.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        String error = (String) req.getAttribute("error");

        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html><head><title>Login - Feedback Portal</title></head><body style='font-family:sans-serif; margin:40px;'>");
        out.println("<h2>Student Feedback Portal - Login</h2>");
        if (error != null) {
            out.println("<p style='color:red;'>" + error + "</p>");
        }
        out.println("<form method='post' action='" + resp.encodeURL("login") + "'>");
        out.println("  Username: <input type='text' name='username' required /><br/><br/>");
        out.println("  Password: <input type='password' name='password' required /><br/><br/>");
        out.println("  <button type='submit'>Login</button>");
        out.println("</form>");
        out.println("<p style='color:#666; font-size:0.9em;'>Demo credentials: <code>student</code> / <code>java123</code></p>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (("student".equals(user) || "student2".equals(user)) && "java123".equals(pass)) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            resp.sendRedirect(resp.encodeRedirectURL("feedback"));
        } else {
            req.setAttribute("error", "Invalid username or password");
            doGet(req, resp);
        }
    }
}