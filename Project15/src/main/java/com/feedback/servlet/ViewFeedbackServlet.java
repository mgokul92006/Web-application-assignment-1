package com.feedback.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedback.model.FeedbackDAO;
import com.feedback.model.FeedbackDAOImpl;
import com.feedback.model.Feedback;

@WebServlet("/ViewFeedbackServlet")
public class ViewFeedbackServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        FeedbackDAO dao = new FeedbackDAOImpl();
        List<Feedback> list = dao.getAllFeedbacks();

        request.setAttribute("feedbackList", list);

        request.getRequestDispatcher("/viewfeedback.jsp").forward(request, response);
    }
}
