package com.myapp.controller;

import com.myapp.dao.FeedbackDao;
import com.myapp.dto.FeedbackDto;
import com.myapp.payload.response.SaveFeedbackResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@CrossOrigin
public class FeedbackController {
    @Autowired
    private FeedbackDao feedbackDao;

    @PostMapping(path = "/savefeedback")
    @ResponseStatus(code = HttpStatus.OK)
    public void saveFeedback(@RequestBody FeedbackDto feedbackDto){
        feedbackDao.saveFeedback(feedbackDto);
//        return ResponseEntity.ok(response);
    }

    @GetMapping(path = "/getfeedback/{email}")
    public ResponseEntity<FeedbackDto> getFeedbackByEmail(@PathVariable String email){
        FeedbackDto feedbackDto=feedbackDao.getFeedbackByEmail(email);
        return ResponseEntity.ok(feedbackDto);
    }
}
