package com.feedback.servlet;

import com.feedback.model.Feedback;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");

        HttpSession session = req.getSession(false);
        String user = (String) session.getAttribute("user");

        AtomicInteger activeUsers = (AtomicInteger) getServletContext().getAttribute("activeUsers");
        List<Feedback> feedbackList = (List<Feedback>) getServletContext().getAttribute("feedbackList");

        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html><head><title>Student Feedback Portal</title></head><body style='font-family:sans-serif; margin:30px;'>");

        out.println("<div style='display:flex; justify-content:space-between; align-items:center; background:#222; color:#fff; padding:12px 20px;'>");
        out.println("  <strong>Student Feedback Portal</strong>");
        out.println("  <div>Logged in as <strong>" + user + "</strong> | Active Users: <strong>" + activeUsers.get() + "</strong> | <a style='color:#ff8a80;' href='" + resp.encodeURL("logout") + "'>Logout</a></div>");
        out.println("</div><br/>");

        out.println("<h3>Submit Course Feedback</h3>");
        out.println("<form method='post' action='" + resp.encodeURL("feedback") + "' style='background:#f9f9f9; padding:15px; border:1px solid #ddd; max-width:500px;'>");
        out.println("  Course: <input type='text' name='course' placeholder='e.g. Advanced Java' required /><br/><br/>");
        out.println("  Rating (1-5): <select name='rating'>");
        out.println("    <option value='5'>5 - Excellent</option>");
        out.println("    <option value='4'>4 - Good</option>");
        out.println("    <option value='3'>3 - Average</option>");
        out.println("    <option value='2'>2 - Poor</option>");
        out.println("    <option value='1'>1 - Very Poor</option>");
        out.println("  </select><br/><br/>");
        out.println("  Comments:<br/><textarea name='comments' rows='3' cols='45' required></textarea><br/><br/>");
        out.println("  <button type='submit'>Submit Feedback</button>");
        out.println("</form><br/>");

        out.println("<h3>All Submitted Feedback (" + feedbackList.size() + ")</h3>");
        if (feedbackList.isEmpty()) {
            out.println("<p>No feedback submitted yet.</p>");
        } else {
            out.println("<table border='1' cellpadding='8' cellspacing='0' style='border-collapse:collapse; width:100%; max-width:800px;'>");
            out.println("  <tr style='background:#eee;'><th>Student</th><th>Course</th><th>Rating</th><th>Comments</th><th>Time</th></tr>");
            for (Feedback f : feedbackList) {
                out.println("  <tr>");
                out.println("    <td>" + escapeHtml(f.getStudentName()) + "</td>");
                out.println("    <td>" + escapeHtml(f.getCourse()) + "</td>");
                out.println("    <td>" + f.getRating() + " / 5</td>");
                out.println("    <td>" + escapeHtml(f.getComments()) + "</td>");
                out.println("    <td>" + f.getSubmittedAt() + "</td>");
                out.println("  </tr>");
            }
            out.println("</table>");
        }
        out.println("</body></html>");
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String user = (String) session.getAttribute("user");

        String course = req.getParameter("course");
        int rating = Integer.parseInt(req.getParameter("rating"));
        String comments = req.getParameter("comments");

        List<Feedback> feedbackList = (List<Feedback>) getServletContext().getAttribute("feedbackList");
        feedbackList.add(new Feedback(user, course, rating, comments));

        resp.sendRedirect(resp.encodeRedirectURL("feedback"));
    }

    private String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}