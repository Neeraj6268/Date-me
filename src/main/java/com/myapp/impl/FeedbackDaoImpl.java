package com.myapp.impl;

import com.myapp.dao.FeedbackDao;
import com.myapp.dto.FeedbackDto;
import com.myapp.entity.Feedback;
import com.myapp.payload.response.SaveFeedbackResponse;
import com.myapp.repositry.FeedbackRepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackDaoImpl implements FeedbackDao {
    @Autowired
    private FeedbackRepositry feedbackRepositry;
    @Override
    public SaveFeedbackResponse saveFeedback(FeedbackDto feedbackDto) {
        Feedback feedback=new Feedback(feedbackDto.getId(),feedbackDto.getName(),
                feedbackDto.getEmail(),feedbackDto.getFeedbackMessage());
        feedbackRepositry.save(feedback);

        SaveFeedbackResponse saveFeedbackResponse=
                new SaveFeedbackResponse("FeedBack Save Successfully!!");

        return saveFeedbackResponse;
    }

    @Override
    public FeedbackDto getFeedbackByEmail(String email) {
        Feedback feedback=feedbackRepositry.findByEmail(email);
        FeedbackDto feedbackDto=null;
        if(feedback !=null) {
             feedbackDto = new FeedbackDto(feedback.getId(), feedback.getName()
                    , feedback.getEmail(), feedback.getFeedbackMessage());
        }
        return feedbackDto;
    }
}
