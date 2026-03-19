package se.jensen.natsuki.behotel.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.jensen.natsuki.behotel.dto.BookingRequestDto;
import se.jensen.natsuki.behotel.dto.BookingResponseDto;
import se.jensen.natsuki.behotel.service.BookingService;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    //Allowed only for Admin
    @GetMapping("/admin")
    public ResponseEntity<List<BookingResponseDto>> getAllBookings() {
        List<BookingResponseDto> bookings = bookingService.getBookings();
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingResponseDto> getBookingById(@PathVariable Long bookingId) {
        BookingResponseDto response = bookingService.findBookingById(bookingId);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<BookingResponseDto> createReservation(@RequestParam Long roomId, @RequestBody BookingRequestDto request) {
        BookingResponseDto response = bookingService.createReservation(roomId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //Update the existing booking
    @PutMapping("/{bookingId}")
    public ResponseEntity<BookingResponseDto> updateBooking(@PathVariable Long bookingId, @RequestBody BookingRequestDto request) {
        BookingResponseDto response = bookingService.updateBooking(bookingId, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{bookingId}/cancel")
    public ResponseEntity<BookingResponseDto> cancelBooking(@PathVariable Long bookingId) {
        BookingResponseDto response = bookingService.cancelBooking(bookingId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{bookingId}/admin-delete")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long bookingId) {
        bookingService.deleteBooking(bookingId);
        return ResponseEntity.noContent().build();
    }
}
