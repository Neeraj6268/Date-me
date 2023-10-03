package com.myapp.dao;

import com.myapp.dto.FeedbackDto;
import com.myapp.payload.response.SaveFeedbackResponse;

public interface FeedbackDao {
    public SaveFeedbackResponse saveFeedback(FeedbackDto feedbackDto);
    public FeedbackDto getFeedbackByEmail(String email);
}
