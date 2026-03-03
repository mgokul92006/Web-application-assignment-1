package com.feedback.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedback.model.FeedbackDAO;
import com.feedback.model.FeedbackDAOImpl;
import com.feedback.model.Feedback;

@WebServlet("/UpdateFeedbackServlet")
public class UpdateFeedbackServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        FeedbackDAO dao = new FeedbackDAOImpl();
        Feedback feedback = dao.getFeedbackById(id);

        request.setAttribute("feedback", feedback);
        request.getRequestDispatcher("/updatefeedback.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("feedbackid"));
        String name = request.getParameter("customername");
        String email = request.getParameter("email");
        int rating = Integer.parseInt(request.getParameter("rating"));
        String comments = request.getParameter("comments");

        Feedback feedback = new Feedback(id, name, email, rating, comments);

        FeedbackDAO dao = new FeedbackDAOImpl();
        dao.updateFeedback(feedback);

        response.sendRedirect("ViewFeedbackServlet");
    }
}