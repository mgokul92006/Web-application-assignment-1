package com.feedback.model;

import java.util.List;

public interface FeedbackDAO {
    boolean addFeedback(Feedback feedback);
    List<Feedback> getAllFeedbacks();
    Feedback getFeedbackById(int id);
    boolean updateFeedback(Feedback feedback);
    boolean deleteFeedback(int id);
}

