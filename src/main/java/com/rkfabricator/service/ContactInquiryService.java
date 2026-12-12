

package com.rkfabricator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rkfabricator.entity.ContactInquiry;
import com.rkfabricator.repository.ContactInquiryRepository;

@Service
public class ContactInquiryService {

    private final ContactInquiryRepository repository;

    // Constructor
    public ContactInquiryService(ContactInquiryRepository repository) {
        this.repository = repository;
    }

    // Save customer enquiry
    public ContactInquiry saveEnquiry(ContactInquiry enquiry) {
        enquiry.setStatus("PENDING");
        return repository.save(enquiry);
    }

    // Get all customer enquiries
    public List<ContactInquiry> getAllEnquiries() {
        return repository.findAll();
    }

    // Get enquiry by ID
    public ContactInquiry getEnquiryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Delete enquiry by ID
    public void deleteEnquiry(Long id) {
        repository.deleteById(id);
    }
    public ContactInquiry updateStatus(Long id, String status) {
        ContactInquiry enquiry = repository.findById(id).orElse(null);

        if (enquiry == null) {
            return null;
        }

        enquiry.setStatus(status);
        return repository.save(enquiry);
    }
}


