package com.feedback.listener;

import com.feedback.model.Feedback;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    @Override
    public void contextInitialized(ServletContextEvent e) {
        ServletContext ctx = e.getServletContext();
        List<Feedback> feedbackList = new CopyOnWriteArrayList<>();
        ctx.setAttribute("feedbackList", feedbackList);
        ctx.setAttribute("activeUsers", new AtomicInteger(0));
        System.out.println("[AppListener] FeedbackPortal initialized.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent e) {
        System.out.println("[AppListener] FeedbackPortal shutting down.");
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        AtomicInteger active = (AtomicInteger) se.getSession().getServletContext().getAttribute("activeUsers");
        if (active != null) {
            active.incrementAndGet();
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        AtomicInteger active = (AtomicInteger) se.getSession().getServletContext().getAttribute("activeUsers");
        if (active != null) {
            active.updateAndGet(val -> Math.max(0, val - 1));
        }
    }
}