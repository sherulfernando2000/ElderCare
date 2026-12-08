package com.esu.eldercare.booking;

import com.esu.eldercare.user.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for caregiver bookings.
 */
@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingDto> create(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody BookingRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.create(user.getId(), req));
    }

    @GetMapping("/mine")
    public List<BookingDto> listMine(@AuthenticationPrincipal User user) {
        return bookingService.listForSenior(user.getId());
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('CAREGIVER','ADMIN')")
    public List<BookingDto> listAll() {
        return bookingService.listAll();
    }

    @PatchMapping("/{id}/cancel")
    public BookingDto cancel(@PathVariable Long id) {
        return bookingService.cancel(id);
    }
}
