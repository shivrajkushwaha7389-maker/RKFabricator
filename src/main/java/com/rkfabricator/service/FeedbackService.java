
package com.rkfabricator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rkfabricator.entity.Feedback;
import com.rkfabricator.repository.FeedbackRepository;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // Submit new feedback
    public Feedback submitFeedback(Feedback feedback) {

        if (feedback.getCustomerName() == null ||
                feedback.getCustomerName().trim().isEmpty()) {
            throw new RuntimeException("Customer name is required");
        }

        if (feedback.getComment() == null ||
                feedback.getComment().trim().isEmpty()) {
            throw new RuntimeException("Feedback comment is required");
        }

        if (feedback.getRating() == null ||
                feedback.getRating() < 1 ||
                feedback.getRating() > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        feedback.setIsApproved(false);

        return feedbackRepository.save(feedback);
    }

    // Get all feedback for admin
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    // Get only approved feedback for public website
    public List<Feedback> getApprovedFeedback() {
        return feedbackRepository.findByIsApprovedTrue();
    }

    // Approve feedback
    public Feedback approveFeedback(Long id) {

        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));

        feedback.setIsApproved(true);

        return feedbackRepository.save(feedback);
    }

    // Delete feedback
    public void deleteFeedback(Long id) {

        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));

        feedbackRepository.delete(feedback);
    }
}
