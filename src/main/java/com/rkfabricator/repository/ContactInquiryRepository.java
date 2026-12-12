
package com.rkfabricator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rkfabricator.entity.ContactInquiry;

@Repository
public interface ContactInquiryRepository
        extends JpaRepository<ContactInquiry, Long> {

}
