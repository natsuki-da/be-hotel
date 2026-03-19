package se.jensen.natsuki.behotel.dto;

import se.jensen.natsuki.behotel.enums.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record BookingResponseDto(
        Long bookingId,
        LocalDate checkedInDate,
        LocalDate checkedOutDate,
        String guestFirstName,
        String guestLastName,
        String guestTelephoneNumber,
        String guestEmail,
        Integer guestCount,
        Status.BookingStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
