package se.jensen.natsuki.behotel.dto;

import jakarta.validation.constraints.*;
import se.jensen.natsuki.behotel.enums.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record BookingRequestDto(
        @NotNull
        @FutureOrPresent
        LocalDate checkedInDate,

        @NotNull
        @Future
        LocalDate checkedOutDate,

        @NotBlank
        String guestFirstName,

        @NotBlank
        String guestLastName,

        @NotBlank
        String guestTelephoneNumber,

        @NotBlank
        @Email
        String guestEmail,

        @NotNull
        @Positive
        Integer guestCount,

        @NotNull
        Status.BookingStatus status
) {
    @AssertTrue(message = "チェックアウト日はチェックイン日より後である必要があります")
    public boolean isValidPeriod() {
        if (checkedInDate == null || checkedOutDate == null) return true;
        return checkedOutDate.isAfter(checkedInDate);
    }
}
