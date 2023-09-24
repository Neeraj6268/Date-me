package com.myapp.dao;

import com.myapp.dto.FeedbackDto;

public interface FeedbackDao {
    public String saveFeedback(FeedbackDto feedbackDto);
    public FeedbackDto getFeedbackByEmail(String email);
}
