
package com.rkfabricator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rkfabricator.entity.Feedback;
import com.rkfabricator.service.FeedbackService;

@RestController
@RequestMapping("/api/feedback")
public class PublicFeedbackController {

    private final FeedbackService feedbackService;

    public PublicFeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping("/approved")
    public List<Feedback> getApprovedFeedback() {
        return feedbackService.getApprovedFeedback();
    }
}
