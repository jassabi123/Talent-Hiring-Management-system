
package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.InterviewFeedback;

public interface InterviewFeedbackService {
    Object addFeedback(Object obj);
    List<Object> getAllFeedbacks();
    List<InterviewFeedback> getFeedbacksByJobApplication(Long jobApplicationId);
}