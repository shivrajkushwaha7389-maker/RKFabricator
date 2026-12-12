
package com.rkfabricator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.rkfabricator.entity.Feedback;
import com.rkfabricator.service.FeedbackService;

@RestController
@RequestMapping("/api/admin/feedback")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "http://localhost:5174"
})
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    // Submit new feedback
    @PostMapping("/submit")
    public Feedback submitFeedback(@RequestBody Feedback feedback) {
        return feedbackService.submitFeedback(feedback);
    }

    // Get all feedback
    @GetMapping
    public List<Feedback> getAllFeedback() {
        return feedbackService.getAllFeedback();
    }

    // Approve feedback
    @PutMapping("/approve/{id}")
    public Feedback approveFeedback(@PathVariable Long id) {
        return feedbackService.approveFeedback(id);
    }

    // Delete feedback
    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
        return "Feedback deleted successfully";
    }
}
