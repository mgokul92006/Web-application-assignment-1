package com.feedback.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedback.model.Feedback;
import com.feedback.model.FeedbackDAO;
import com.feedback.model.FeedbackDAOImpl;

@WebServlet("/AddFeedbackServlet")
public class AddFeedbackServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("customername");
        String email = request.getParameter("email");
        int rating = Integer.parseInt(request.getParameter("rating"));
        String comments = request.getParameter("comments");

        Feedback feedback = new Feedback(name, email, rating, comments);

        FeedbackDAO dao = new FeedbackDAOImpl();
        boolean status = dao.addFeedback(feedback);

        if (status) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        } else {
            response.getWriter().println("Insert failed");
        }
    }
}