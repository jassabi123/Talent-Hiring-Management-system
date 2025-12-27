
package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.InterviewFeedback;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {

    private List<Object> feedbacks = new ArrayList<>();

    
    public Object addFeedback(Object obj) {
        feedbacks.add(obj);
        return obj;
    }

    
    public List<Object> getAllFeedbacks() {
        return feedbacks;
    }

    
    public List<InterviewFeedback> getFeedbacksByJobApplication(Long jobApplicationId) {
        throw new UnsupportedOperationException("Unimplemented method 'getFeedbacksByJobApplication'");
    }
}
