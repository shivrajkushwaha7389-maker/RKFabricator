
package com.rkfabricator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.rkfabricator.entity.Feedback;
import com.rkfabricator.service.FeedbackService;

@RestController
@RequestMapping("/api/admin/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    // Admin: Get all feedback
    @GetMapping
    public List<Feedback> getAllFeedback() {
        return feedbackService.getAllFeedback();
    }

    // Public: Submit feedback
    @PostMapping("/submit")
    public Feedback submitFeedback(@RequestBody Feedback feedback) {
        return feedbackService.submitFeedback(feedback);
    }

    // Admin: Approve feedback
    @PutMapping("/approve/{id}")
    public Feedback approveFeedback(@PathVariable Long id) {
        return feedbackService.approveFeedback(id);
    }

    // Admin: Delete feedback
    @DeleteMapping("/{id}")
    public void deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
    }

    // Public: Get approved feedback
    @GetMapping("/approved")
    public List<Feedback> getApprovedFeedback() {
        return feedbackService.getApprovedFeedback();
    }
}
