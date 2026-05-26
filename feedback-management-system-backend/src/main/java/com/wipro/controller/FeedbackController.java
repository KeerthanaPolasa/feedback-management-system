package com.wipro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wipro.entity.Feedback;
import com.wipro.service.FeedbackService;

@RestController
@RequestMapping("/api/feedback")

@CrossOrigin(
    origins = "http://localhost:4200"
)

public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public Feedback saveFeedback(
            @RequestBody Feedback feedback) {

        return feedbackService.saveFeedback(feedback);

    }

    @GetMapping
    public List<Feedback> getAllFeedbacks() {

        return feedbackService.getAllFeedbacks();

    }

}