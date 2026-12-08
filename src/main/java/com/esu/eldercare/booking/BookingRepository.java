package com.esu.eldercare.booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findBySeniorIdOrderByScheduledAtDesc(Long seniorId);
    List<Booking> findByCaregiverIdOrderByScheduledAtDesc(Long caregiverId);
    List<Booking> findAllByOrderByScheduledAtDesc();
}
