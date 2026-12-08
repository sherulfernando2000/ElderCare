package com.esu.eldercare.pharmacy;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PharmacyRequestRepository extends JpaRepository<PharmacyRequest, Long> {
    List<PharmacyRequest> findByRequesterId(Long requesterId);
    List<PharmacyRequest> findAllByOrderByCreatedAtDesc();
    List<PharmacyRequest> findByStatus(PharmacyStatus status);
}
