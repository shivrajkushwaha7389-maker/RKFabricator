
package com.rkfabricator.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rkfabricator.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByIsApprovedTrue();

}
