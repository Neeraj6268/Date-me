package com.myapp.dao;

import com.myapp.dto.FeedbackDto;
import com.myapp.payload.response.SaveFeedbackResponse;

public interface FeedbackDao {
    public void saveFeedback(FeedbackDto feedbackDto);
    public FeedbackDto getFeedbackByEmail(String email);
}
