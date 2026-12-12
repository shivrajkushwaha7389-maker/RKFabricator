
package com.rkfabricator.controller;
import java.util.Map;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkfabricator.entity.ContactInquiry;
import com.rkfabricator.service.ContactInquiryService;
import java.util.List;
@RestController
@RequestMapping("/api/inquiries")
@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "https://rk-admin-frontend-production.up.railway.app"
	})
public class ContactInquiryController {

    private final ContactInquiryService service;

    public ContactInquiryController(ContactInquiryService service) {
        this.service = service;
    }

    // Save customer enquiry
    @PostMapping
    public ResponseEntity<ContactInquiry> saveEnquiry(
            @RequestBody ContactInquiry enquiry) {

        ContactInquiry saved = service.saveEnquiry(enquiry);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Get all enquiries
    @GetMapping
    public ResponseEntity<List<ContactInquiry>> getAllEnquiries() {

        return ResponseEntity.ok(service.getAllEnquiries());
    }

    // Get enquiry by ID
    @GetMapping("/{id}")
    public ResponseEntity<ContactInquiry> getEnquiryById(
            @PathVariable Long id) {

        ContactInquiry enquiry = service.getEnquiryById(id);

        if (enquiry == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(enquiry);
    }

    // Delete enquiry
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnquiry(
            @PathVariable Long id) {

        service.deleteEnquiry(id);

        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}/status")
    public ResponseEntity<ContactInquiry> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        String status = request.get("status");

        if (status == null ||
            !List.of("PENDING", "IN_PROGRESS", "COMPLETED").contains(status)) {
            return ResponseEntity.badRequest().build();
        }

        ContactInquiry updated = service.updateStatus(id, status);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }
}

